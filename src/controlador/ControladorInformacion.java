package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

import modelo.Personaje;
import vista.Vista;
import vista.VistaMenu;
import vista.VistaInformacion;

public class ControladorInformacion implements ActionListener {

    private Vista vista;
    private VistaInformacion vistaInformacion;
    private VistaMenu vistaMenu;

    private ArrayList<Personaje> personajes;

    public ControladorInformacion(Vista vista,
            VistaInformacion vistaInformacion,
            VistaMenu vistaMenu,
            ArrayList<Personaje> personajes) {

        this.vista = vista;
        this.vistaInformacion = vistaInformacion;
        this.vistaMenu = vistaMenu;

        this.personajes = personajes;

        for (Personaje personaje : personajes) {
            vistaInformacion.comboPersonajes.addItem(personaje);
        }

        this.vistaInformacion.comboPersonajes.addActionListener(this);
        this.vistaInformacion.btnVolver.addActionListener(this);

        actualizarInformacion();
    }

    public void mostrarInformacion() {

        actualizarInformacion();

        vista.cambiarVistaCentral(vistaInformacion);
    }

    private void actualizarInformacion() {

        Personaje personaje =
                (Personaje) vistaInformacion.comboPersonajes.getSelectedItem();

        if (personaje != null) {

            String informacion = "";

            informacion += "NOMBRE: " + personaje.getNombre() + "\n\n";
            informacion += "NACIONALIDAD: "
                    + personaje.getNacionalidad() + "\n";

            informacion += "EDAD: " + personaje.getEdad() + "\n";
            informacion += "ESTATURA: " + personaje.getEstatura() + "\n";
            informacion += "PESO: " + personaje.getPeso() + " kg\n\n";

            informacion += "POTENCIA: " + personaje.getPotencia() + "\n";
            informacion += "VELOCIDAD: " + personaje.getVelocidad() + "\n";
            informacion += "FÍSICO: " + personaje.getFisico() + "\n\n";

            informacion += "HISTORIA:\n";
            informacion += personaje.getHistoria();

            vistaInformacion.txtInformacion.setText(informacion);
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == vistaInformacion.comboPersonajes) {

            actualizarInformacion();
        }

        if (e.getSource() == vistaInformacion.btnVolver) {

            vista.cambiarVistaCentral(vistaMenu);
        }
    }
}
