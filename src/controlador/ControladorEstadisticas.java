package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import modelo.Personaje;
import vista.Vista;
import vista.VistaMenu;
import vista.VistaEstadisticas;

public class ControladorEstadisticas implements ActionListener {

    private Vista vista;
    private VistaEstadisticas vistaEstadisticas;
    private VistaMenu vistaMenu;

    private ArrayList<Personaje> personajes;

    public ControladorEstadisticas(Vista vista,
            VistaEstadisticas vistaEstadisticas,
            VistaMenu vistaMenu,
            ArrayList<Personaje> personajes) {

        this.vista = vista;
        this.vistaEstadisticas = vistaEstadisticas;
        this.vistaMenu = vistaMenu;

        this.personajes = personajes;

        this.vistaEstadisticas.btnVolver.addActionListener(this);
    }

    public void mostrarEstadisticas() {

        actualizarEstadisticas();

        vista.cambiarVistaCentral(vistaEstadisticas);
    }

    private void actualizarEstadisticas() {

        String texto = "";

        texto += "PERSONAJE       VICTORIAS       DERROTAS\n";
        texto += "---------------------------------------------\n";

        for (Personaje personaje : personajes) {

            texto += String.format(
                    "%-16s %-16d %-10d",
                    personaje.getNombre(),
                    personaje.getVictorias(),
                    personaje.getDerrotas()
            );

            texto += "\n";
        }

        vistaEstadisticas.txtEstadisticas.setText(texto);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vistaEstadisticas.btnVolver) {

            vista.cambiarVistaCentral(vistaMenu);
        }
    }
}