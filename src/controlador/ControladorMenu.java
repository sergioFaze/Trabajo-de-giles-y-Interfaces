package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import vista.Vista;
import vista.VistaMenu;

public class ControladorMenu implements ActionListener {

    private Vista vista;
    private VistaMenu vistaMenu;

    private ControladorSeleccion controladorSeleccion;
    private ControladorInformacion controladorInformacion;
    private ControladorAyuda controladorAyuda;
    private ControladorEstadisticas controladorEstadisticas;

    public ControladorMenu(Vista vista, VistaMenu vistaMenu,ControladorSeleccion controladorSeleccion,ControladorInformacion controladorInformacion,ControladorAyuda controladorAyuda,ControladorEstadisticas controladorEstadisticas) {

        this.vista = vista;
        this.vistaMenu = vistaMenu;

        this.controladorSeleccion = controladorSeleccion;
        this.controladorInformacion = controladorInformacion;
        this.controladorAyuda = controladorAyuda;
        this.controladorEstadisticas = controladorEstadisticas;

        this.vistaMenu.btnHistoria.addActionListener(this);
        this.vistaMenu.btnEnfrentamiento.addActionListener(this);
        this.vistaMenu.btnInformacion.addActionListener(this);
        this.vistaMenu.btnAyuda.addActionListener(this);
        this.vistaMenu.btnEstadisticas.addActionListener(this);
        this.vistaMenu.btnSalir.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vistaMenu.btnHistoria) {

            controladorSeleccion.iniciarModoHistoria();
        }

        if (e.getSource() == vistaMenu.btnEnfrentamiento) {

            controladorSeleccion.iniciarModoEnfrentamiento();
        }

        if (e.getSource() == vistaMenu.btnInformacion) {

            controladorInformacion.mostrarInformacion();
        }

        if (e.getSource() == vistaMenu.btnAyuda) {

            controladorAyuda.mostrarAyuda();
        }

        if (e.getSource() == vistaMenu.btnEstadisticas) {

            controladorEstadisticas.mostrarEstadisticas();
        }

        if (e.getSource() == vistaMenu.btnSalir) {

            System.exit(0);
        }
    }
}