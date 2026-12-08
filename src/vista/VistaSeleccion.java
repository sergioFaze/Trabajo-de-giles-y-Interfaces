
package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextArea;
import javax.swing.BorderFactory;
import javax.swing.SwingConstants;
import javax.swing.ImageIcon;

import modelo.Personaje;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Image;
import java.net.URL;
import java.util.ArrayList;

public class VistaSeleccion extends JPanel {

    private static final long serialVersionUID = 1L;

    public JLabel lblTitulo;
    public JLabel lblEstado;
    public JLabel lblJugadorElegido;
    public JLabel lblCPUElegido;

    public JPanel panelPersonajes;
    public JTextArea txtDatos;

    public JButton btnConfirmar;
    public JButton btnVolver;
    public JButton btnCambiarJugador;

    private ArrayList<JButton> botonesPersonajes;
    private ArrayList<Personaje> personajesDeBotones;

    private Personaje personajeSeleccionadoHistoria;
    private Personaje jugadorSeleccionado;
    private Personaje cpuSeleccionada;

    private String modo;
    private int faseEnfrentamiento;

    public VistaSeleccion() {

        setLayout(null);
        setPreferredSize(new Dimension(1184, 761));
        setSize(1184, 761);
        setBackground(new Color(30, 30, 40));

        botonesPersonajes = new ArrayList<JButton>();
        personajesDeBotones = new ArrayList<Personaje>();

        faseEnfrentamiento = 0;

        // TITULO

        lblTitulo = new JLabel("SELECCIONA PERSONAJE");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 28));
        lblTitulo.setBounds(30, 15, 650, 45);
        add(lblTitulo);

        // ESTADO

        lblEstado = new JLabel("Elige tu personaje");
        lblEstado.setForeground(Color.YELLOW);
        lblEstado.setFont(new Font("Arial", Font.BOLD, 17));
        lblEstado.setBounds(30, 65, 600, 30);
        add(lblEstado);

        // DATOS

        JLabel lblDatos = new JLabel("DATOS DEL PERSONAJE");
        lblDatos.setForeground(Color.WHITE);
        lblDatos.setFont(new Font("Arial", Font.BOLD, 20));
        lblDatos.setBounds(650, 110, 400, 35);
        add(lblDatos);

        txtDatos = new JTextArea();
        txtDatos.setEditable(false);
        txtDatos.setLineWrap(true);
        txtDatos.setWrapStyleWord(true);
        txtDatos.setFont(new Font("Arial", Font.PLAIN, 16));
        txtDatos.setBackground(new Color(45, 45, 55));
        txtDatos.setForeground(Color.WHITE);
        txtDatos.setBounds(650, 155, 450, 210);
        add(txtDatos);

        // JUGADOR

        lblJugadorElegido = new JLabel("JUGADOR: Sin seleccionar");
        lblJugadorElegido.setForeground(Color.GREEN);
        lblJugadorElegido.setFont(new Font("Arial", Font.BOLD, 16));
        lblJugadorElegido.setBounds(650, 385, 450, 30);
        add(lblJugadorElegido);

        // CPU

        lblCPUElegido = new JLabel("CPU: Sin seleccionar");
        lblCPUElegido.setForeground(Color.ORANGE);
        lblCPUElegido.setFont(new Font("Arial", Font.BOLD, 16));
        lblCPUElegido.setBounds(650, 425, 450, 30);
        add(lblCPUElegido);

        // CAMBIAR JUGADOR

        btnCambiarJugador = new JButton("CAMBIAR JUGADOR");
        btnCambiarJugador.setBounds(650, 485, 190, 35);
        add(btnCambiarJugador);

        // BOTONES INFERIORES

        btnConfirmar = new JButton("SELECCIONAR");
        btnConfirmar.setFont(new Font("Arial", Font.BOLD, 17));
        btnConfirmar.setBounds(760, 650, 230, 50);
        add(btnConfirmar);

        btnVolver = new JButton("VOLVER");
        btnVolver.setBounds(30, 680, 130, 35);
        add(btnVolver);

        // PANEL DE PERSONAJES

        panelPersonajes = new JPanel();
        panelPersonajes.setLayout(null);
        panelPersonajes.setBackground(new Color(20, 20, 25));
        panelPersonajes.setBounds(25, 110, 570, 370);
        add(panelPersonajes);
    }

    // -------------------------------------------------
    // ESTABLECER EL MODO DE JUEGO
    // -------------------------------------------------

    public void establecerModo(String modo) {

        this.modo = modo;

        personajeSeleccionadoHistoria = null;
        jugadorSeleccionado = null;
        cpuSeleccionada = null;

        faseEnfrentamiento = 0;

        txtDatos.setText("");

        lblJugadorElegido.setText("JUGADOR: Sin seleccionar");
        lblCPUElegido.setText("CPU: Sin seleccionar");

        btnCambiarJugador.setVisible(false);

        if (modo.equals("HISTORIA")) {

            lblTitulo.setText("MODO HISTORIA");
            lblEstado.setText("Elige tu personaje");

            btnConfirmar.setText("COMENZAR HISTORIA");

        } else {

            lblTitulo.setText("MODO ENFRENTAMIENTO");
            lblEstado.setText("Elige el personaje del jugador");

            btnConfirmar.setText("SIGUIENTE: ELEGIR RIVAL");
        }

    }

    public String obtenerModo() {
        return modo;
    }

    // -------------------------------------------------
    // CARGAR LOS 15 PERSONAJES
    // -------------------------------------------------

    public void cargarPersonajes(
            ArrayList<Personaje> todos,
            ArrayList<Personaje> disponibles) {

        panelPersonajes.removeAll();

        botonesPersonajes.clear();
        personajesDeBotones.clear();

        int columna = 0;
        int fila = 0;

        for (Personaje personaje : todos) {

            JButton boton = new JButton(personaje.getNombre());

            boton.setBounds(
                    10 + columna * 112,
                    8 + fila * 115,
                    102,
                    105
            );

            boton.setFont(new Font("Arial", Font.BOLD, 12));

            boton.setBackground(new Color(65, 65, 75));
            boton.setForeground(Color.WHITE);

            boton.setFocusPainted(false);

            boton.setVerticalTextPosition(SwingConstants.BOTTOM);
            boton.setHorizontalTextPosition(SwingConstants.CENTER);
            boton.setIconTextGap(2);

            // CARGAR IMAGEN

            ImageIcon imagen = cargarImagen(personaje);

            if (imagen != null) {
                boton.setIcon(imagen);
            } else {
                System.out.println(
                        "No se encuentra la imagen de: "
                        + personaje.getNombre()
                );
            }

            // DISPONIBILIDAD

            boolean disponible;

            if ("ENFRENTAMIENTO".equals(modo)) {

                disponible = true;

            } else {

                disponible = disponibles != null
                        && disponibles.contains(personaje);
            }

            boton.setEnabled(disponible);

            if (disponible) {

                boton.setBorder(
                        BorderFactory.createLineBorder(
                                Color.GRAY, 1
                        )
                );

            } else {

                boton.setBorder(
                        BorderFactory.createLineBorder(
                                Color.DARK_GRAY, 1
                        )
                );

                boton.setToolTipText("PERSONAJE BLOQUEADO");
            }

            botonesPersonajes.add(boton);
            personajesDeBotones.add(personaje);

            panelPersonajes.add(boton);

            columna++;

            if (columna == 5) {
                columna = 0;
                fila++;
            }
        }

        panelPersonajes.revalidate();
        panelPersonajes.repaint();
    }

    // -------------------------------------------------
    // CARGAR IMAGEN DEL PERSONAJE
    // -------------------------------------------------

    private ImageIcon cargarImagen(Personaje personaje) {

        String nombre = obtenerNombreArchivo(personaje);

        URL recurso = VistaSeleccion.class.getResource(
                "/img/" + nombre
        );

        if (recurso == null) {
            return null;
        }

        ImageIcon icono = new ImageIcon(recurso);

        Image imagen = icono.getImage().getScaledInstance(
                85,
                75,
                Image.SCALE_SMOOTH
        );

        return new ImageIcon(imagen);
    }

    // -------------------------------------------------
    // OBTENER NOMBRE REAL DEL ARCHIVO
    // -------------------------------------------------

    private String obtenerNombreArchivo(Personaje personaje) {

        String nombre = personaje.getNombre()
                .toLowerCase()
                .replace(" ", "")
                .replace(".", "")
                .replace("-", "");

        switch (nombre) {

            case "ryu":
                return "Ryu.png";

            case "ken":
                return "ken.png";

            case "guile":
                return "guile.png";

            case "chunli":
                return "Chun-Li.png";

            case "honda":
                return "honda.png";

            case "dhalsim":
                return "Dhalsim.png";

            case "blanka":
                return "blanka.png";

            case "vega":
                return "Vega.png";

            case "zangief":
                return "zamgief.png";

            case "deejay":
                return "dee jay.png";

            case "thawk":
                return "T.Hawk.png";

            case "cammy":
                return "Cammy.png";

            case "balrog":
                return "Barlog.png";

            case "sagat":
                return "sagat.png";

            case "mbison":
                return "M.Bison.png";

            default:
                return null;
        }
    }

    // -------------------------------------------------
    // OBTENER BOTONES Y PERSONAJES
    // -------------------------------------------------

    public ArrayList<JButton> getBotonesPersonajes() {
        return botonesPersonajes;
    }

    public Personaje getPersonajeDeBoton(JButton boton) {

        int posicion = botonesPersonajes.indexOf(boton);

        if (posicion >= 0) {
            return personajesDeBotones.get(posicion);
        }

        return null;
    }

    // -------------------------------------------------
    // SELECCIONAR PERSONAJE EN HISTORIA
    // -------------------------------------------------

    public void seleccionarPersonajeHistoria(Personaje personaje) {

        personajeSeleccionadoHistoria = personaje;

        mostrarDatosPersonaje(personaje);

        actualizarBordes();

        lblEstado.setText(
                "Personaje seleccionado: " + personaje.getNombre()
        );
    }

    public Personaje getPersonajeSeleccionadoHistoria() {
        return personajeSeleccionadoHistoria;
    }

    // -------------------------------------------------
    // SELECCIONAR JUGADOR
    // -------------------------------------------------

    public void seleccionarJugador(Personaje personaje) {

        jugadorSeleccionado = personaje;

        mostrarDatosPersonaje(personaje);

        lblJugadorElegido.setText(
                "JUGADOR: " + personaje.getNombre()
        );

        lblEstado.setText(
                "Jugador seleccionado: " + personaje.getNombre()
        );

        actualizarBordes();
    }

    // -------------------------------------------------
    // SELECCIONAR CPU
    // -------------------------------------------------

    public void seleccionarCPU(Personaje personaje) {

        cpuSeleccionada = personaje;

        mostrarDatosPersonaje(personaje);

        lblCPUElegido.setText(
                "CPU: " + personaje.getNombre()
        );

        lblEstado.setText(
                "Rival seleccionado: " + personaje.getNombre()
        );

        actualizarBordes();
    }

    public Personaje getJugadorSeleccionado() {
        return jugadorSeleccionado;
    }

    public Personaje getCPUSeleccionada() {
        return cpuSeleccionada;
    }

    // -------------------------------------------------
    // FASES DEL ENFRENTAMIENTO
    // -------------------------------------------------

    public void setFaseEnfrentamiento(int fase) {

        faseEnfrentamiento = fase;

        btnCambiarJugador.setVisible(true);

        if (fase == 0) {

            lblEstado.setText(
                    "Elige el personaje del jugador"
            );

            btnConfirmar.setText(
                    "SIGUIENTE: ELEGIR RIVAL"
            );

        } else {

            lblEstado.setText(
                    "Ahora elige el personaje de la CPU"
            );

            btnConfirmar.setText(
                    "COMENZAR COMBATE"
            );
        }

        actualizarBordes();
    }

    public int getFaseEnfrentamiento() {
        return faseEnfrentamiento;
    }

    // -------------------------------------------------
    // MOSTRAR INFORMACIÓN DEL PERSONAJE
    // -------------------------------------------------

    private void mostrarDatosPersonaje(Personaje personaje) {

        String datos = "";

        datos += "NOMBRE: " + personaje.getNombre() + "\n\n";

        datos += "NACIONALIDAD: "
                + personaje.getNacionalidad() + "\n";

        datos += "EDAD: " + personaje.getEdad() + "\n";

        datos += "ESTATURA: "
                + personaje.getEstatura() + "\n";

        datos += "PESO: " + personaje.getPeso() + " kg\n\n";

        datos += "POTENCIA: " + personaje.getPotencia() + "\n";

        datos += "VELOCIDAD: " + personaje.getVelocidad() + "\n";

        datos += "FÍSICO: " + personaje.getFisico() + "\n\n";

        datos += "HISTORIA:\n";
        datos += personaje.getHistoria();

        txtDatos.setText(datos);
    }

    // -------------------------------------------------
    // ACTUALIZAR LOS BORDES
    // -------------------------------------------------

    private void actualizarBordes() {

        for (int i = 0; i < botonesPersonajes.size(); i++) {

            JButton boton = botonesPersonajes.get(i);

            Personaje personaje = personajesDeBotones.get(i);

            if ("HISTORIA".equals(modo)) {

                if (personaje == personajeSeleccionadoHistoria) {

                    boton.setBorder(
                            BorderFactory.createLineBorder(
                                    Color.ORANGE, 4
                            )
                    );

                } else {

                    boton.setBorder(
                            BorderFactory.createLineBorder(
                                    Color.GRAY, 1
                            )
                    );
                }

            } else {

                if (personaje == jugadorSeleccionado) {

                    boton.setBorder(
                            BorderFactory.createLineBorder(
                                    Color.GREEN, 4
                            )
                    );

                } else if (personaje == cpuSeleccionada) {

                    boton.setBorder(
                            BorderFactory.createLineBorder(
                                    Color.ORANGE, 4
                            )
                    );

                } else {

                    boton.setBorder(
                            BorderFactory.createLineBorder(
                                    Color.GRAY, 1
                            )
                    );
                }
            }
        }

        panelPersonajes.repaint();
    }
}
