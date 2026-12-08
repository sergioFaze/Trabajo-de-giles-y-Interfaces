package vista;

import javax.swing.JPanel;
import javax.swing.JLabel;
import javax.swing.JButton;
import javax.swing.JTextArea;

import java.awt.Color;
import java.awt.Font;

public class VistaAyuda extends JPanel {

    private static final long serialVersionUID = 1L;

    public JTextArea txtAyuda;
    public JButton btnVolver;

    public VistaAyuda() {

        setLayout(null);
        setBackground(new Color(30, 30, 40));

        JLabel titulo = new JLabel("AYUDA DEL JUEGO");
        titulo.setForeground(Color.WHITE);
        titulo.setFont(new Font("Arial", Font.BOLD, 32));
        titulo.setBounds(420, 40, 400, 50);
        add(titulo);

        txtAyuda = new JTextArea();

        txtAyuda.setEditable(false);
        txtAyuda.setLineWrap(true);
        txtAyuda.setWrapStyleWord(true);

        txtAyuda.setFont(new Font("Arial", Font.PLAIN, 16));

        txtAyuda.setText(
                "BIENVENIDO A STREET FIGHTER\n\n"
                + "El objetivo del juego es derrotar a los rivales "
                + "utilizando las acciones disponibles.\n\n"

                + "ATACAR:\n"
                + "Realiza un ataque con una fuerza aleatoria "
                + "basada en la potencia del personaje. "
                + "Consume energía y resta vida al rival.\n\n"

                + "DEFENDER:\n"
                + "Intenta bloquear el ataque del contrario. "
                + "La defensa depende de la velocidad y consume "
                + "la mitad del valor generado.\n\n"

                + "DESCANSAR:\n"
                + "Recupera energía en función del atributo físico "
                + "del luchador. Durante el descanso el personaje "
                + "queda indefenso ante los ataques.\n\n"

                + "MODO HISTORIA:\n"
                + "Elige un personaje y derrota a cinco rivales. "
                + "Después tendrás que enfrentarte a M.Bison.\n\n"

                + "MODO ENFRENTAMIENTO:\n"
                + "Elige libremente tu personaje y el rival "
                + "al que quieres enfrentarte.\n\n"

                + "Todos los luchadores comienzan con 100 puntos "
                + "de vida y 100 puntos de energía."
        );

        txtAyuda.setBounds(130, 130, 920, 480);
        add(txtAyuda);

        btnVolver = new JButton("VOLVER");
        btnVolver.setBounds(30, 680, 130, 35);
        add(btnVolver);
    }
}