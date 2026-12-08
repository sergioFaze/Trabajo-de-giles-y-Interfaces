package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import java.awt.Color;
import java.awt.Font;

public class VistaMenu extends JPanel {

    private static final long serialVersionUID = 1L;

    public JButton btnHistoria;
    public JButton btnEnfrentamiento;
    public JButton btnInformacion;
    public JButton btnAyuda;
    public JButton btnEstadisticas;
    public JButton btnSalir;

    public VistaMenu() {

        setLayout(null);
        setBackground(new Color(25, 25, 35));

        JLabel lblTitulo = new JLabel("STREET FIGHTER");
        lblTitulo.setForeground(Color.WHITE);
        lblTitulo.setFont(new Font("Arial", Font.BOLD, 48));
        lblTitulo.setBounds(350, 70, 600, 70);
        add(lblTitulo);

        JLabel lblSubtitulo = new JLabel("ELIGE TU MODO DE JUEGO");
        lblSubtitulo.setForeground(Color.LIGHT_GRAY);
        lblSubtitulo.setFont(new Font("Arial", Font.BOLD, 20));
        lblSubtitulo.setBounds(430, 160, 400, 40);
        add(lblSubtitulo);

        btnHistoria = new JButton("MODO HISTORIA");
        btnHistoria.setFont(new Font("Arial", Font.BOLD, 20));
        btnHistoria.setBounds(390, 240, 400, 55);
        add(btnHistoria);

        btnEnfrentamiento = new JButton("ENFRENTAMIENTO");
        btnEnfrentamiento.setFont(new Font("Arial", Font.BOLD, 20));
        btnEnfrentamiento.setBounds(390, 320, 400, 55);
        add(btnEnfrentamiento);

        btnInformacion = new JButton("INFORMACIÓN DE PERSONAJES");
        btnInformacion.setFont(new Font("Arial", Font.BOLD, 18));
        btnInformacion.setBounds(390, 400, 400, 55);
        add(btnInformacion);

        btnAyuda = new JButton("AYUDA");
        btnAyuda.setFont(new Font("Arial", Font.BOLD, 18));
        btnAyuda.setBounds(390, 480, 400, 55);
        add(btnAyuda);

        btnEstadisticas = new JButton("ESTADÍSTICAS");
        btnEstadisticas.setFont(new Font("Arial", Font.BOLD, 18));
        btnEstadisticas.setBounds(390, 560, 400, 55);
        add(btnEstadisticas);

        btnSalir = new JButton("SALIR");
        btnSalir.setFont(new Font("Arial", Font.BOLD, 16));
        btnSalir.setBounds(520, 650, 140, 40);
        add(btnSalir);
    }
}
