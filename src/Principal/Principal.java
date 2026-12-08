package Principal;

import java.util.ArrayList;

import javax.swing.SwingUtilities;

import controlador.ControladorAyuda;
import controlador.ControladorCombate;
import controlador.ControladorEstadisticas;
import controlador.ControladorInformacion;
import controlador.ControladorMenu;
import controlador.ControladorSeleccion;
import modelo.Personaje;
import modelo.DatosPersonajes;

import vista.Vista;
import vista.VistaMenu;
import vista.VistaSeleccion;
import vista.VistaCombate;
import vista.VistaInformacion;
import vista.VistaAyuda;
import vista.VistaEstadisticas;

public class Principal {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            // CREACIÓN DE LA VENTANA PRINCIPAL

            Vista vista = new Vista();

            // CREACIÓN DE LAS VISTAS

            VistaMenu vistaMenu = new VistaMenu();

            VistaSeleccion vistaSeleccion = new VistaSeleccion();
            VistaCombate vistaCombate = new VistaCombate();
            VistaInformacion vistaInformacion =new VistaInformacion();
            VistaAyuda vistaAyuda = new VistaAyuda();
            VistaEstadisticas vistaEstadisticas =new VistaEstadisticas();
            // CREACIÓN DE LOS PERSONAJES

            ArrayList<Personaje> personajes = DatosPersonajes.crearPersonajes();

            // CREACIÓN DE LOS CONTROLADORES

            ControladorCombate controladorCombate =new ControladorCombate(vista,vistaCombate,vistaMenu,vistaSeleccion,personajes);

            ControladorSeleccion controladorSeleccion =
                    new ControladorSeleccion(
                            vista,
                            vistaSeleccion,
                            vistaMenu,
                            personajes,
                            controladorCombate
                    );
            controladorCombate.setControladorSeleccion(
                    controladorSeleccion
            );
            ControladorInformacion controladorInformacion =
                    new ControladorInformacion(
                            vista,
                            vistaInformacion,
                            vistaMenu,
                            personajes
                    );

            ControladorAyuda controladorAyuda =
                    new ControladorAyuda(
                            vista,
                            vistaAyuda,
                            vistaMenu
                    );

            ControladorEstadisticas controladorEstadisticas =
                    new ControladorEstadisticas(
                            vista,
                            vistaEstadisticas,
                            vistaMenu,
                            personajes
                    );

            ControladorMenu controladorMenu =
                    new ControladorMenu(
                            vista,
                            vistaMenu,
                            controladorSeleccion,
                            controladorInformacion,
                            controladorAyuda,
                            controladorEstadisticas
                    );

            // MOSTRAR EL MENÚ PRINCIPAL

            vista.cambiarVistaCentral(vistaMenu);

            vista.setLocationRelativeTo(null);
            vista.setVisible(true);
        });
    }
}