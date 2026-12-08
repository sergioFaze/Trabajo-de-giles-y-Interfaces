package modelo;

import java.util.ArrayList;

public class DatosPersonajes {

    public static ArrayList<Personaje> crearPersonajes() {

        ArrayList<Personaje> personajes = new ArrayList<Personaje>();

        personajes.add(new Personaje(
                "RYU", "JAPÓN", 26, "1,75 m", 85,
                30, 29, 31,
                "Luchador entrenado por Gouken famoso por su potente "
                + "Hadoken, golpe ganador con el que derrotó a Sagat "
                + "en el primer torneo y lo hirió gravemente."
        ));

        personajes.add(new Personaje(
                "KEN", "EEUU", 25, "1,75 m", 86,
                32, 31, 27,
                "Descendiente de una rica familia estadounidense. "
                + "Discípulo de Gouken igual que Ryu, pretende ser "
                + "el mejor luchador del mundo."
        ));

        personajes.add(new Personaje(
                "GUILE", "EEUU", 42, "1,85 m", 100,
                34, 25, 31,
                "Ingresa al torneo para poner a M.Bison bajo custodia "
                + "por ser el asesino de su mejor amigo Charlie."
        ));

        personajes.add(new Personaje(
                "CHUN-LI", "CHINA", 19, "1,65 m", 58,
                20, 35, 35,
                "Artista marcial experta y oficial de la Interpol. "
                + "Busca venganza por la muerte de su padre a manos "
                + "de M.Bison."
        ));

        personajes.add(new Personaje(
                "HONDA", "JAPÓN", 40, "1,89 m", 170,
                40, 20, 30,
                "Luchador de sumo profesional de Japón que entra "
                + "al torneo para demostrar que el sumo es el "
                + "mejor estilo de lucha del mundo."
        ));

        personajes.add(new Personaje(
                "DHALSIM", "INDIA", 58, "1,76 m", 65,
                27, 34, 29,
                "Pacifista que entra en el torneo para recaudar "
                + "dinero para su aldea. Su meditación le permite "
                + "expulsar fuego y estirar su cuerpo."
        ));

        personajes.add(new Personaje(
                "BLANKA", "BRASIL", 27, "1,84 m", 98,
                29, 34, 27,
                "Hombre brasileño cuyo cuerpo ha sido infectado "
                + "con demasiada clorofila. Es famoso por su "
                + "movimiento especial eléctrico."
        ));

        personajes.add(new Personaje(
                "VEGA", "ESPAÑA", 24, "1,86 m", 80,
                27, 39, 24,
                "Luchador español contratado por Shadaloo. "
                + "Mezcla una rápida habilidad de esquiva "
                + "parecida a la esgrima con una potente garra."
        ));

        personajes.add(new Personaje(
                "ZANGIEF", "RUSIA", 44, "2,13 m", 160,
                38, 22, 30,
                "Luchador ruso acostumbrado a entrenar con grandes "
                + "osos. Es lento, pero tiene una gran fuerza."
        ));

        personajes.add(new Personaje(
                "DEE JAY", "JAMAICA", 31, "1,89 m", 87,
                28, 28, 34,
                "Cantante interesado en el torneo como medio para "
                + "ganar popularidad. Su fortaleza está en sus puños."
        ));

        personajes.add(new Personaje(
                "T.HAWK", "MÉXICO", 39, "2,06 m", 112,
                36, 24, 30,
                "Ingresa al torneo para vengar a sus compatriotas "
                + "por la destrucción de su asentamiento."
        ));

        personajes.add(new Personaje(
                "CAMMY", "REINO UNIDO", 26, "1,68 m", 65,
                23, 40, 27,
                "Especialista de las fuerzas especiales del ejército "
                + "británico, conocidas como Delta Red."
        ));

        personajes.add(new Personaje(
                "BALROG", "EEUU", 35, "1,98 m", 118,
                39, 24, 27,
                "Exboxeador profesional que trabaja bajo las órdenes "
                + "de M.Bison en la organización Shadaloo."
        ));

        personajes.add(new Personaje(
                "SAGAT", "TAILANDIA", 49, "2,25 m", 150,
                37, 31, 22,
                "Integrante de Shadaloo que busca vengarse de Ryu "
                + "por la cicatriz que le causó en el pecho."
        ));

        personajes.add(new Personaje(
                "M.BISON", "DESCONOCIDA", 51, "2,10 m", 115,
                34, 32, 34,
                "Líder de la organización criminal Shadaloo y "
                + "organizador principal del torneo."
        ));

        return personajes;
    }
}