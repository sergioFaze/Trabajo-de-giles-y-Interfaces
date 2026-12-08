
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;
import java.util.Collections;

import javax.swing.Timer;
import javax.swing.JOptionPane;

import modelo.Personaje;
import modelo.Combate;
import modelo.Combate.Accion;
import modelo.Combate.ResultadoTurno;

import vista.Vista;
import vista.VistaMenu;
import vista.VistaSeleccion;
import vista.VistaCombate;

public class ControladorCombate implements ActionListener {

    private Vista vista;
    private VistaCombate vistaCombate;
    private VistaMenu vistaMenu;
    private VistaSeleccion vistaSeleccion;

    private ArrayList<Personaje> personajes;
    private ArrayList<Personaje> desbloqueadosHistoria;
    private ArrayList<Personaje> rivalesHistoria;

    private Personaje jugadorActual;
    private Personaje cpuActual;

    private Combate combate;

    private ControladorSeleccion controladorSeleccion;

    private boolean modoHistoria;
    private int rivalesDerrotados;

    private String dificultad;

    public ControladorCombate(Vista vista,
            VistaCombate vistaCombate,
            VistaMenu vistaMenu,
            VistaSeleccion vistaSeleccion,
            ArrayList<Personaje> personajes) {

        this.vista = vista;
        this.vistaCombate = vistaCombate;
        this.vistaMenu = vistaMenu;
        this.vistaSeleccion = vistaSeleccion;

        this.personajes = personajes;

        this.combate = new Combate();

        this.desbloqueadosHistoria = new ArrayList<Personaje>();
        this.rivalesHistoria = new ArrayList<Personaje>();

        this.modoHistoria = false;
        this.rivalesDerrotados = 0;

        this.dificultad = "NORMAL";

        this.vistaCombate.btnAtacar.addActionListener(this);
        this.vistaCombate.btnDefender.addActionListener(this);
        this.vistaCombate.btnDescansar.addActionListener(this);
        this.vistaCombate.btnVolver.addActionListener(this);
    }

    // CONECTA CON EL CONTROLADOR DE SELECCION

    public void setControladorSeleccion(
            ControladorSeleccion controladorSeleccion) {

        this.controladorSeleccion = controladorSeleccion;
    }

    // PREPARA UNA NUEVA PARTIDA DE HISTORIA

    public void prepararNuevaHistoria() {

        desbloqueadosHistoria.clear();

        for (int i = 0; i < 5; i++) {

            desbloqueadosHistoria.add(personajes.get(i));
        }

        rivalesDerrotados = 0;
        modoHistoria = true;
    }

    public ArrayList<Personaje> getPersonajesDisponiblesHistoria() {

        return new ArrayList<Personaje>(desbloqueadosHistoria);
    }

    // INICIA EL MODO HISTORIA

    public void iniciarHistoria(Personaje jugador) {

        modoHistoria = true;

        jugadorActual = jugador;

        jugadorActual.reiniciar();

        rivalesDerrotados = 0;

        rivalesHistoria.clear();

        for (Personaje personaje : personajes) {

            if (personaje != jugadorActual
                    && !personaje.getNombre().equals("M.BISON")) {

                rivalesHistoria.add(personaje);
            }
        }

        Collections.shuffle(rivalesHistoria);

        siguienteCombateHistoria();
    }

    // ELIGE EL SIGUIENTE RIVAL DE HISTORIA

    private void siguienteCombateHistoria() {

        if (rivalesDerrotados < 5) {

            cpuActual = rivalesHistoria.get(rivalesDerrotados);

        } else {

            cpuActual = buscarPersonaje("M.BISON");
        }

        iniciarPantallaCombate();
    }

    // INICIA EL MODO ENFRENTAMIENTO

    public void iniciarEnfrentamiento(Personaje jugador,
            Personaje cpu) {

        modoHistoria = false;

        jugadorActual = jugador;
        cpuActual = cpu;

        iniciarPantallaCombate();
    }

    // PREPARA LOS DOS LUCHADORES Y MUESTRA LA PANTALLA

    private void iniciarPantallaCombate() {

        jugadorActual.reiniciar();
        cpuActual.reiniciar();

        vistaCombate.lblJugador.setText(
                "JUGADOR: " + jugadorActual.getNombre());

        vistaCombate.lblCPU.setText(
                "CPU: " + cpuActual.getNombre());

        vistaCombate.actualizarEstado(
                jugadorActual.getVida(),
                jugadorActual.getCansancio(),
                cpuActual.getVida(),
                cpuActual.getCansancio()
        );

        vistaCombate.lblMensaje.setText("¡Elige tu acción!");

        // GIF INICIAL DEL COMBATE
        vistaCombate.mostrarGif("descansar.gif");

        vistaCombate.activarBotones(true);

        vista.cambiarVistaCentral(vistaCombate);
    }

    // BUSCA UN PERSONAJE POR SU NOMBRE

    private Personaje buscarPersonaje(String nombre) {

        for (Personaje personaje : personajes) {

            if (personaje.getNombre().equals(nombre)) {
                return personaje;
            }
        }

        return null;
    }

    // DETECTA LOS BOTONES PULSADOS

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vistaCombate.btnAtacar) {

            // GIF DE ATAQUE
            vistaCombate.mostrarGif("atacar.gif");

            realizarTurno(Accion.ATACAR);

        } else if (e.getSource() == vistaCombate.btnDefender) {

            // GIF DE DEFENSA
            vistaCombate.mostrarGif("defender.gif");

            realizarTurno(Accion.DEFENDER);

        } else if (e.getSource() == vistaCombate.btnDescansar) {

            // GIF DE DESCANSO
            vistaCombate.mostrarGif("descansar.gif");

            realizarTurno(Accion.DESCANSAR);

        } else if (e.getSource() == vistaCombate.btnVolver) {

            vistaCombate.activarBotones(false);

            if (modoHistoria) {
                cancelarHistoria();
            }

            vista.cambiarVistaCentral(vistaMenu);
        }
    }

    // REALIZA UN TURNO COMPLETO

    private void realizarTurno(Accion accionJugador) {

        Accion accionCPU = combate.elegirAccionCPU(
                jugadorActual,
                cpuActual,
                dificultad
        );

        ResultadoTurno resultado = combate.realizarTurno(
                jugadorActual,
                cpuActual,
                accionJugador,
                accionCPU
        );

        vistaCombate.actualizarEstado(
                jugadorActual.getVida(),
                jugadorActual.getCansancio(),
                cpuActual.getVida(),
                cpuActual.getCansancio()
        );

        vistaCombate.lblMensaje.setText(resultado.getMensaje());

        if (resultado.isTerminado()) {

            vistaCombate.activarBotones(false);

            finalizarCombate(resultado);
        }
    }

    // GESTIONA EL RESULTADO DEL COMBATE

    private void finalizarCombate(ResultadoTurno resultado) {

        Personaje ganador = resultado.getGanador();

        boolean haGanadoJugador = ganador == jugadorActual;

        if (haGanadoJugador) {

            jugadorActual.registrarVictoria();
            cpuActual.registrarDerrota();

            vistaCombate.lblMensaje.setText(
                    "¡VICTORIA! Has derrotado a "
                    + cpuActual.getNombre());

            if (modoHistoria) {

                // SI EL RIVAL ES M.BISON, TERMINA LA HISTORIA.

                if (cpuActual.getNombre().equals("M.BISON")) {

                    Timer temporizador = new Timer(1800, e -> {

                        JOptionPane.showMessageDialog(vista,
                                "¡ENHORABUENA! Has completado el modo historia.");

                        cancelarHistoria();

                        vista.cambiarVistaCentral(vistaMenu);
                    });

                    temporizador.setRepeats(false);
                    temporizador.start();

                } else {

                    if (!desbloqueadosHistoria.contains(cpuActual)) {

                        desbloqueadosHistoria.add(cpuActual);
                    }

                    rivalesDerrotados++;

                    Timer temporizador = new Timer(1800, e -> {

                        jugadorActual.reiniciar();

                        siguienteCombateHistoria();
                    });

                    temporizador.setRepeats(false);
                    temporizador.start();
                }

            } else {

                Timer temporizador = new Timer(1800, e -> {

                    JOptionPane.showMessageDialog(vista,
                            "¡Has ganado el enfrentamiento!");

                    vista.cambiarVistaCentral(vistaMenu);
                });

                temporizador.setRepeats(false);
                temporizador.start();
            }

        } else {

            jugadorActual.registrarDerrota();
            cpuActual.registrarVictoria();

            vistaCombate.lblMensaje.setText(
                    "DERROTA. Has perdido contra "
                    + cpuActual.getNombre());

            Timer temporizador = new Timer(1800, e -> {

                JOptionPane.showMessageDialog(vista,
                        "Has perdido el combate.");

                if (modoHistoria) {

                    // SE REINICIA EL PROGRESO DE RIVALES.

                    rivalesDerrotados = 0;

                    if (controladorSeleccion != null) {

                        controladorSeleccion.mostrarSeleccion("HISTORIA");
                    }

                } else {

                    vista.cambiarVistaCentral(vistaMenu);
                }
            });

            temporizador.setRepeats(false);
            temporizador.start();
        }
    }

    // SALE DEL MODO HISTORIA Y REINICIA SUS DESBLOQUEOS

    public void cancelarHistoria() {

        modoHistoria = false;

        rivalesDerrotados = 0;

        desbloqueadosHistoria.clear();

        for (int i = 0; i < 5; i++) {

            desbloqueadosHistoria.add(personajes.get(i));
        }
    }
}

