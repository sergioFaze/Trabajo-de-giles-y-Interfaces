package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JTextArea;

import modelo.Personaje;

import java.awt.Color;
import java.awt.Font;

public class VistaInformacion extends JPanel {

    private static final long serialVersionUID = 1L;

    public JComboBox<Personaje> comboPersonajes;
    public JTextArea txtInformacion;
    public JButton btnVolver;

    public VistaInformacion() {

        setLayout(null);
        setBackground(new Color(30, 30, 40));

        JLabel titulo = new JLabel("INFORMACIÓN DE PERSONAJES");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 30));
        titulo.setBounds(300, 50, 650, 50);
        add(titulo);

        JLabel etiqueta = new JLabel("Selecciona un luchador:");
        etiqueta.setForeground(Color.WHITE);
        etiqueta.setFont(new Font("Arial", Font.BOLD, 18));
        etiqueta.setBounds(200, 150, 300, 35);
        add(etiqueta);

        comboPersonajes = new JComboBox<Personaje>();
        comboPersonajes.setBounds(480, 150, 350, 35);
        add(comboPersonajes);

        txtInformacion = new JTextArea();
        txtInformacion.setEditable(false);
        txtInformacion.setLineWrap(true);
        txtInformacion.setWrapStyleWord(true);
        txtInformacion.setFont(new Font("Arial", Font.PLAIN, 18));
        txtInformacion.setBounds(200, 230, 780, 300);
        add(txtInformacion);

        btnVolver = new JButton("VOLVER");
        btnVolver.setBounds(30, 680, 130, 35);
        add(btnVolver);
    }
}