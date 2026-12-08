package modelo;

import java.util.Random;

public class Combate {

    public enum Accion {
        ATACAR,
        DEFENDER,
        DESCANSAR
    }

    private Random aleatorio;

    public Combate() {
        aleatorio = new Random();
    }

    private int generarValor(int atributo) {

        int minimo = (int) Math.ceil(atributo * 0.5);

        return aleatorio.nextInt(atributo - minimo + 1) + minimo;
    }

    public Accion elegirAccionCPU(Personaje jugador,
            Personaje cpu, String dificultad) {

        int numero = aleatorio.nextInt(100);

        if (cpu.getCansancio() < 30) {
            return Accion.DESCANSAR;
        }

        if (jugador.getPotencia() > 35 && numero < 30) {
            return Accion.DEFENDER;
        }

        if (dificultad.equals("FÁCIL")) {

            if (numero < 25) {
                return Accion.DESCANSAR;
            } else if (numero < 45) {
                return Accion.DEFENDER;
            } else {
                return Accion.ATACAR;
            }

        } else if (dificultad.equals("DIFÍCIL")) {

            if (numero < 15) {
                return Accion.DESCANSAR;
            } else if (numero < 40) {
                return Accion.DEFENDER;
            } else {
                return Accion.ATACAR;
            }

        } else {

            if (numero < 20) {
                return Accion.DESCANSAR;
            } else if (numero < 40) {
                return Accion.DEFENDER;
            } else {
                return Accion.ATACAR;
            }
        }
    }

    public ResultadoTurno realizarTurno(Personaje jugador,
            Personaje cpu, Accion accionJugador, Accion accionCPU) {

        int ataqueJugador = 0;
        int ataqueCPU = 0;

        int defensaJugador = 0;
        int defensaCPU = 0;

        int recuperacionJugador = 0;
        int recuperacionCPU = 0;

        boolean accionJugadorCorrecta = true;
        boolean accionCPUCorrecta = true;

        String mensaje = "";

        // ACCIÓN DEL JUGADOR

        if (accionJugador == Accion.ATACAR) {

            ataqueJugador = generarValor(jugador.getPotencia());

            accionJugadorCorrecta =
                    jugador.consumirCansancio(ataqueJugador);

        } else if (accionJugador == Accion.DEFENDER) {

            defensaJugador = generarValor(jugador.getVelocidad());

            int coste = (int) Math.ceil(defensaJugador / 2.0);

            accionJugadorCorrecta =
                    jugador.consumirCansancio(coste);

        } else {

            recuperacionJugador = generarValor(jugador.getFisico());

            jugador.recuperarCansancio(recuperacionJugador);
        }

        // ACCIÓN DE LA CPU

        if (accionCPU == Accion.ATACAR) {

            ataqueCPU = generarValor(cpu.getPotencia());

            accionCPUCorrecta =
                    cpu.consumirCansancio(ataqueCPU);

        } else if (accionCPU == Accion.DEFENDER) {

            defensaCPU = generarValor(cpu.getVelocidad());

            int coste = (int) Math.ceil(defensaCPU / 2.0);

            accionCPUCorrecta =
                    cpu.consumirCansancio(coste);

        } else {

            recuperacionCPU = generarValor(cpu.getFisico());

            cpu.recuperarCansancio(recuperacionCPU);
        }

        // SI FALLA EL JUGADOR, SU ATAQUE O DEFENSA NO TIENE EFECTO

        if (!accionJugadorCorrecta) {
            ataqueJugador = 0;
            defensaJugador = 0;
            mensaje += "El jugador no tiene energía suficiente. ";
        }

        // SI FALLA LA CPU, SU ATAQUE O DEFENSA NO TIENE EFECTO

        if (!accionCPUCorrecta) {
            ataqueCPU = 0;
            defensaCPU = 0;
            mensaje += "La CPU no tiene energía suficiente. ";
        }

        // DAÑO QUE RECIBE CADA LUCHADOR

        int danioJugador = 0;
        int danioCPU = 0;

        // EL JUGADOR ATACA

        if (accionJugador == Accion.ATACAR
                && accionJugadorCorrecta) {

            if (accionCPU == Accion.DEFENDER
                    && accionCPUCorrecta) {

                danioCPU = Math.max(0,
                        ataqueJugador - defensaCPU);

            } else {

                danioCPU = ataqueJugador;
            }
        }

        // LA CPU ATACA

        if (accionCPU == Accion.ATACAR
                && accionCPUCorrecta) {

            if (accionJugador == Accion.DEFENDER
                    && accionJugadorCorrecta) {

                danioJugador = Math.max(0,
                        ataqueCPU - defensaJugador);

            } else {

                danioJugador = ataqueCPU;
            }
        }

        jugador.recibirDanio(danioJugador);
        cpu.recibirDanio(danioCPU);

        mensaje += "Jugador: " + accionJugador
                + " | CPU: " + accionCPU;

        if (danioCPU > 0) {
            mensaje += " | Daño al rival: " + danioCPU;
        }

        if (danioJugador > 0) {
            mensaje += " | Daño recibido: " + danioJugador;
        }

        boolean terminado =
                jugador.getVida() <= 0 || cpu.getVida() <= 0;

        Personaje ganador = null;

        if (terminado) {

            if (jugador.getVida() <= 0
                    && cpu.getVida() <= 0) {

                // Si los dos mueren, gana quien haya causado
                // más daño durante ese turno.
                if (danioCPU > danioJugador) {
                    ganador = cpu;
                } else {
                    ganador = jugador;
                }

            } else if (cpu.getVida() <= 0) {

                ganador = jugador;

            } else {

                ganador = cpu;
            }
        }

        return new ResultadoTurno(
                mensaje,
                terminado,
                ganador,
                danioCPU,
                danioJugador
        );
    }

    public static class ResultadoTurno {

        private String mensaje;
        private boolean terminado;
        private Personaje ganador;
        private int danioCPU;
        private int danioJugador;

        public ResultadoTurno(String mensaje, boolean terminado,
                Personaje ganador, int danioCPU, int danioJugador) {

            this.mensaje = mensaje;
            this.terminado = terminado;
            this.ganador = ganador;
            this.danioCPU = danioCPU;
            this.danioJugador = danioJugador;
        }

        public String getMensaje() {
            return mensaje;
        }

        public boolean isTerminado() {
            return terminado;
        }

        public Personaje getGanador() {
            return ganador;
        }

        public int getDanioCPU() {
            return danioCPU;
        }

        public int getDanioJugador() {
            return danioJugador;
        }
    }
}
