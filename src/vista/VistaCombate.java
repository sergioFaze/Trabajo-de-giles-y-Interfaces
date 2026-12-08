

package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JProgressBar;
import javax.swing.ImageIcon;
import java.net.URL;

import java.awt.Color;
import java.awt.Font;
import javax.swing.SwingConstants;
import java.net.URL;
import javax.swing.ImageIcon;

public class VistaCombate extends JPanel {

    private static final long serialVersionUID = 1L;

    public JLabel lblJugador;
    public JLabel lblCPU;

    public JLabel lblVidaJugador;
    public JLabel lblVidaCPU;

    public JLabel lblCansancioJugador;
    public JLabel lblCansancioCPU;

    public JProgressBar barraVidaJugador;
    public JProgressBar barraVidaCPU;

    public JProgressBar barraCansancioJugador;
    public JProgressBar barraCansancioCPU;

    public JLabel lblMensaje;
    public JLabel lblAnimacion;

    public JButton btnAtacar;
    public JButton btnDefender;
    public JButton btnDescansar;
    public JButton btnVolver;

    public VistaCombate() {

        setLayout(null);
        setBackground(new Color(25, 25, 35));

        JLabel titulo = new JLabel("COMBATE");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 35));
        titulo.setBounds(500, 25, 250, 50);
        add(titulo);

        // JUGADOR

        lblJugador = new JLabel("JUGADOR");
        lblJugador.setForeground(Color.WHITE);
        lblJugador.setFont(new Font("Arial", Font.BOLD, 22));
        lblJugador.setBounds(170, 120, 350, 40);
        add(lblJugador);

        lblVidaJugador = new JLabel("VIDA: 100");
        lblVidaJugador.setForeground(Color.WHITE);
        lblVidaJugador.setBounds(170, 180, 300, 25);
        add(lblVidaJugador);

        barraVidaJugador = new JProgressBar(0, 100);
        barraVidaJugador.setValue(100);
        barraVidaJugador.setStringPainted(true);
        barraVidaJugador.setBounds(170, 215, 350, 25);
        add(barraVidaJugador);

        lblCansancioJugador = new JLabel("ENERGÍA: 100");
        lblCansancioJugador.setForeground(Color.WHITE);
        lblCansancioJugador.setBounds(170, 260, 300, 25);
        add(lblCansancioJugador);

        barraCansancioJugador = new JProgressBar(0, 100);
        barraCansancioJugador.setValue(100);
        barraCansancioJugador.setStringPainted(true);
        barraCansancioJugador.setBounds(170, 295, 350, 25);
        add(barraCansancioJugador);

        // CPU

        lblCPU = new JLabel("CPU");
        lblCPU.setForeground(Color.WHITE);
        lblCPU.setFont(new Font("Arial", Font.BOLD, 22));
        lblCPU.setBounds(700, 120, 350, 40);
        add(lblCPU);

        lblVidaCPU = new JLabel("VIDA: 100");
        lblVidaCPU.setForeground(Color.WHITE);
        lblVidaCPU.setBounds(700, 180, 300, 25);
        add(lblVidaCPU);

        barraVidaCPU = new JProgressBar(0, 100);
        barraVidaCPU.setValue(100);
        barraVidaCPU.setStringPainted(true);
        barraVidaCPU.setBounds(700, 215, 350, 25);
        add(barraVidaCPU);

        lblCansancioCPU = new JLabel("ENERGÍA: 100");
        lblCansancioCPU.setForeground(Color.WHITE);
        lblCansancioCPU.setBounds(700, 260, 300, 25);
        add(lblCansancioCPU);

        barraCansancioCPU = new JProgressBar(0, 100);
        barraCansancioCPU.setValue(100);
        barraCansancioCPU.setStringPainted(true);
        barraCansancioCPU.setBounds(700, 295, 350, 25);
        add(barraCansancioCPU);

        // ZONA DE ANIMACIÓN GIF

        lblAnimacion = new JLabel();
        lblAnimacion.setHorizontalAlignment(SwingConstants.CENTER);
        lblAnimacion.setVerticalAlignment(SwingConstants.CENTER);

        // Zona más grande para mostrar los GIF
        lblAnimacion.setBounds(325, 320, 500, 200);

        add(lblAnimacion);

        // MENSAJE DEL COMBATE

        lblMensaje = new JLabel("Elige tu acción");
        lblMensaje.setForeground(Color.YELLOW);
        lblMensaje.setFont(new Font("Arial", Font.BOLD, 17));
        lblMensaje.setBounds(10, 361, 900, 45);
        add(lblMensaje);

        // BOTONES DE ACCIÓN

        btnAtacar = new JButton("ATACAR");
        btnAtacar.setBounds(10, 453, 200, 55);
        add(btnAtacar);

        btnDefender = new JButton("DEFENDER");
        btnDefender.setBounds(10, 519, 200, 55);
        add(btnDefender);

        btnDescansar = new JButton("DESCANSAR");
        btnDescansar.setBounds(10, 585, 200, 55);
        add(btnDescansar);

        btnVolver = new JButton("ABANDONAR");
        btnVolver.setBounds(30, 680, 150, 35);
        add(btnVolver);
    }

    // MUESTRA EL GIF CORRESPONDIENTE




public void mostrarGif(String nombreGif) {

    URL recurso = getClass().getResource(
        "/gifs/" + nombreGif
    );

    if (recurso == null) {

        System.out.println("ERROR: NO SE ENCUENTRA EL GIF");
        System.out.println("/gifs/" + nombreGif);

        lblAnimacion.setIcon(null);
        lblAnimacion.setText("GIF NO ENCONTRADO");
        lblAnimacion.setForeground(Color.WHITE);

    } else {

        ImageIcon icono = new ImageIcon(recurso);

        int ancho = icono.getIconWidth();
        int alto = icono.getIconHeight();

        // CENTRAR EL GIF Y MOSTRARLO ENTERO
        int anchoPanel = getWidth() > 0 ? getWidth() : 1150;

        int x = (anchoPanel - ancho) / 2;

        lblAnimacion.setBounds(
            x,
            320,
            ancho,
            alto
        );

        lblAnimacion.setText("");
        lblAnimacion.setIcon(icono);

        System.out.println("GIF CARGADO: "
                + ancho + " x " + alto);
    }

    lblAnimacion.revalidate();
    lblAnimacion.repaint();
}



    // ACTUALIZA LAS BARRAS DE VIDA Y ENERGÍA

    public void actualizarEstado(
            int vidaJugador,
            int energiaJugador,
            int vidaCPU,
            int energiaCPU) {

        barraVidaJugador.setValue(Math.max(0, vidaJugador));
        barraCansancioJugador.setValue(Math.max(0, energiaJugador));

        barraVidaCPU.setValue(Math.max(0, vidaCPU));
        barraCansancioCPU.setValue(Math.max(0, energiaCPU));

        lblVidaJugador.setText("VIDA: " + vidaJugador);
        lblCansancioJugador.setText("ENERGÍA: " + energiaJugador);

        lblVidaCPU.setText("VIDA: " + vidaCPU);
        lblCansancioCPU.setText("ENERGÍA: " + energiaCPU);

        // COLORES DE LAS BARRAS

        if (vidaJugador <= 30) {
            barraVidaJugador.setForeground(Color.RED);
        } else {
            barraVidaJugador.setForeground(Color.GREEN);
        }

        if (vidaCPU <= 30) {
            barraVidaCPU.setForeground(Color.RED);
        } else {
            barraVidaCPU.setForeground(Color.GREEN);
        }

        if (energiaJugador <= 30) {
            barraCansancioJugador.setForeground(Color.ORANGE);
        } else {
            barraCansancioJugador.setForeground(Color.CYAN);
        }

        if (energiaCPU <= 30) {
            barraCansancioCPU.setForeground(Color.ORANGE);
        } else {
            barraCansancioCPU.setForeground(Color.CYAN);
        }
    }

    // ACTIVA O DESACTIVA LOS BOTONES

    public void activarBotones(boolean activo) {

        btnAtacar.setEnabled(activo);
        btnDefender.setEnabled(activo);
        btnDescansar.setEnabled(activo);
    }
}
