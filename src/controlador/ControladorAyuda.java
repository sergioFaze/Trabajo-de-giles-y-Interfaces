package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import vista.Vista;
import vista.VistaMenu;
import vista.VistaAyuda;

public class ControladorAyuda implements ActionListener {

    private Vista vista;
    private VistaAyuda vistaAyuda;
    private VistaMenu vistaMenu;

    public ControladorAyuda(Vista vista,
            VistaAyuda vistaAyuda,
            VistaMenu vistaMenu) {

        this.vista = vista;
        this.vistaAyuda = vistaAyuda;
        this.vistaMenu = vistaMenu;

        this.vistaAyuda.btnVolver.addActionListener(this);
    }

    public void mostrarAyuda() {

        vista.cambiarVistaCentral(vistaAyuda);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vistaAyuda.btnVolver) {

            vista.cambiarVistaCentral(vistaMenu);
        }
    }
}
