

package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JOptionPane;

import modelo.Personaje;

import vista.Vista;
import vista.VistaMenu;
import vista.VistaSeleccion;

public class ControladorSeleccion implements ActionListener {

    private Vista vista;
    private VistaSeleccion vistaSeleccion;
    private VistaMenu vistaMenu;

    private ArrayList<Personaje> personajes;

    private ControladorCombate controladorCombate;

    private String modo;

    public ControladorSeleccion(
            Vista vista,
            VistaSeleccion vistaSeleccion,
            VistaMenu vistaMenu,
            ArrayList<Personaje> personajes,
            ControladorCombate controladorCombate) {

        this.vista = vista;
        this.vistaSeleccion = vistaSeleccion;
        this.vistaMenu = vistaMenu;

        this.personajes = personajes;
        this.controladorCombate = controladorCombate;

        this.vistaSeleccion.btnConfirmar.addActionListener(this);
        this.vistaSeleccion.btnVolver.addActionListener(this);
        this.vistaSeleccion.btnCambiarJugador.addActionListener(this);
    }

    // -------------------------------------------------
    // INICIAR MODO HISTORIA
    // -------------------------------------------------

    public void iniciarModoHistoria() {

        controladorCombate.prepararNuevaHistoria();

        mostrarSeleccion("HISTORIA");
    }

    // -------------------------------------------------
    // INICIAR MODO ENFRENTAMIENTO
    // -------------------------------------------------

    public void iniciarModoEnfrentamiento() {

        mostrarSeleccion("ENFRENTAMIENTO");
    }

    // -------------------------------------------------
    // MOSTRAR PANTALLA DE SELECCIÓN
    // -------------------------------------------------

    public void mostrarSeleccion(String modo) {

        this.modo = modo;

        vistaSeleccion.establecerModo(modo);

        ArrayList<Personaje> disponibles =
                new ArrayList<Personaje>();

        if (modo.equals("HISTORIA")) {

            disponibles =
                    controladorCombate
                            .getPersonajesDisponiblesHistoria();
        }

        if (modo.equals("ENFRENTAMIENTO")) {

            disponibles.addAll(personajes);
        }

        vistaSeleccion.cargarPersonajes(
                personajes,
                disponibles
        );

        // CONECTAR LOS BOTONES DE LOS PERSONAJES

        for (JButton boton :
                vistaSeleccion.getBotonesPersonajes()) {

            boton.addActionListener(this);
        }

        vista.cambiarVistaCentral(vistaSeleccion);
    }

    // -------------------------------------------------
    // EVENTOS DE LOS BOTONES
    // -------------------------------------------------

    @Override
    public void actionPerformed(ActionEvent e) {

        // ---------------------------------------------
        // CLIC EN UN PERSONAJE
        // ---------------------------------------------

        if (modo.equals("HISTORIA")) {

            for (JButton boton :
                    vistaSeleccion.getBotonesPersonajes()) {

                if (e.getSource() == boton) {

                    Personaje personaje =
                            vistaSeleccion.getPersonajeDeBoton(boton);

                    if (personaje != null) {

                        vistaSeleccion
                                .seleccionarPersonajeHistoria(personaje);
                    }
                }
            }
        }

        if (modo.equals("ENFRENTAMIENTO")) {

            for (JButton boton :
                    vistaSeleccion.getBotonesPersonajes()) {

                if (e.getSource() == boton) {

                    Personaje personaje =
                            vistaSeleccion.getPersonajeDeBoton(boton);

                    if (vistaSeleccion.getFaseEnfrentamiento() == 0) {

                        // PRIMERA FASE: ELEGIR JUGADOR

                        vistaSeleccion.seleccionarJugador(personaje);

                    } else {

                        // SEGUNDA FASE: ELEGIR CPU

                        if (personaje ==
                                vistaSeleccion.getJugadorSeleccionado()) {

                            JOptionPane.showMessageDialog(
                                    vista,
                                    "Debes elegir un rival diferente."
                            );

                        } else {

                            vistaSeleccion.seleccionarCPU(personaje);
                        }
                    }
                }
            }
        }

        // ---------------------------------------------
        // CONFIRMAR SELECCIÓN
        // ---------------------------------------------

        if (e.getSource() == vistaSeleccion.btnConfirmar) {

            if (modo.equals("HISTORIA")) {

                Personaje jugador =
                        vistaSeleccion
                                .getPersonajeSeleccionadoHistoria();

                if (jugador == null) {

                    JOptionPane.showMessageDialog(
                            vista,
                            "Selecciona un personaje."
                    );

                } else {

                    controladorCombate.iniciarHistoria(jugador);
                }
            }

            if (modo.equals("ENFRENTAMIENTO")) {

                confirmarEnfrentamiento();
            }
        }

        // ---------------------------------------------
        // CAMBIAR EL PERSONAJE DEL JUGADOR
        // ---------------------------------------------

        if (e.getSource() ==
                vistaSeleccion.btnCambiarJugador) {

            if (modo.equals("ENFRENTAMIENTO")) {

                vistaSeleccion.seleccionarCPU(null);

                vistaSeleccion.setFaseEnfrentamiento(0);
            }
        }

        // ---------------------------------------------
        // VOLVER AL MENÚ
        // ---------------------------------------------

        if (e.getSource() == vistaSeleccion.btnVolver) {

            if (modo.equals("HISTORIA")) {

                controladorCombate.cancelarHistoria();
            }

            vista.cambiarVistaCentral(vistaMenu);
        }
    }

    // -------------------------------------------------
    // CONFIRMAR EL MODO ENFRENTAMIENTO
    // -------------------------------------------------

    private void confirmarEnfrentamiento() {

        // PRIMERA FASE: CONFIRMAR JUGADOR

        if (vistaSeleccion.getFaseEnfrentamiento() == 0) {

            Personaje jugador =
                    vistaSeleccion.getJugadorSeleccionado();

            if (jugador == null) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Selecciona primero tu personaje."
                );

            } else {

                vistaSeleccion.setFaseEnfrentamiento(1);
            }

        } else {

            // SEGUNDA FASE: CONFIRMAR CPU

            Personaje jugador =
                    vistaSeleccion.getJugadorSeleccionado();

            Personaje cpu =
                    vistaSeleccion.getCPUSeleccionada();

            if (cpu == null) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Selecciona el personaje de la CPU."
                );

            } else if (jugador == cpu) {

                JOptionPane.showMessageDialog(
                        vista,
                        "Los dos personajes deben ser diferentes."
                );

            } else {

                controladorCombate.iniciarEnfrentamiento(
                        jugador,
                        cpu
                );
            }
        }
    }
}
