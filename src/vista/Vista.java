package vista;

import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.Color;

public class Vista extends JFrame {

    private static final long serialVersionUID = 1L;

    public JPanel panelCentral;

    public Vista() {

        setTitle("Street Fighter");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setBounds(100, 100, 1200, 800);
        setResizable(false);

        JPanel contenido = new JPanel();
        contenido.setLayout(null);
        contenido.setBackground(Color.BLACK);
        setContentPane(contenido);

        panelCentral = new JPanel();
        panelCentral.setLayout(null);
        panelCentral.setBounds(0, 0, 1184, 761);
        contenido.add(panelCentral);
    }

    public void cambiarVistaCentral(JPanel nuevaVista) {

        panelCentral.removeAll();

        nuevaVista.setBounds(0,0,panelCentral.getWidth(),panelCentral.getHeight()
        );

        panelCentral.add(nuevaVista);

        panelCentral.revalidate();
        panelCentral.repaint();
    }
}