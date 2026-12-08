package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextArea;

import java.awt.Color;
import java.awt.Font;

public class VistaEstadisticas extends JPanel {

    private static final long serialVersionUID = 1L;

    public JTextArea txtEstadisticas;
    public JButton btnVolver;

    public VistaEstadisticas() {

        setLayout(null);
        setBackground(new Color(30, 30, 40));

        JLabel titulo = new JLabel("ESTADÍSTICAS");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setBounds(440, 40, 350, 50);
        add(titulo);

        txtEstadisticas = new JTextArea();
        txtEstadisticas.setEditable(false);
        txtEstadisticas.setFont(new Font("Monospaced", Font.PLAIN, 17));
        txtEstadisticas.setBounds(180, 130, 820, 480);
        add(txtEstadisticas);

        btnVolver = new JButton("VOLVER");
        btnVolver.setBounds(30, 680, 130, 35);
        add(btnVolver);
    }
}