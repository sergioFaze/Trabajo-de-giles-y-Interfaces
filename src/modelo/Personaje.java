package modelo;

public class Personaje {

    private String nombre;
    private String nacionalidad;
    private int edad;
    private String estatura;
    private int peso;

    private int potencia;
    private int velocidad;
    private int fisico;

    private String historia;

    private int vida;
    private int cansancio;

    private int victorias;
    private int derrotas;

    public Personaje(String nombre, String nacionalidad, int edad,
            String estatura, int peso, int potencia, int velocidad,
            int fisico, String historia) {

        this.nombre = nombre;
        this.nacionalidad = nacionalidad;
        this.edad = edad;
        this.estatura = estatura;
        this.peso = peso;

        this.potencia = potencia;
        this.velocidad = velocidad;
        this.fisico = fisico;

        this.historia = historia;

        this.vida = 100;
        this.cansancio = 100;

        this.victorias = 0;
        this.derrotas = 0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getNacionalidad() {
        return nacionalidad;
    }

    public int getEdad() {
        return edad;
    }

    public String getEstatura() {
        return estatura;
    }

    public int getPeso() {
        return peso;
    }

    public int getPotencia() {
        return potencia;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public int getFisico() {
        return fisico;
    }

    public String getHistoria() {
        return historia;
    }

    public int getVida() {
        return vida;
    }

    public int getCansancio() {
        return cansancio;
    }

    public int getVictorias() {
        return victorias;
    }

    public int getDerrotas() {
        return derrotas;
    }

    public void reiniciar() {
        vida = 100;
        cansancio = 100;
    }

    public void recibirDanio(int danio) {
        vida = vida - danio;

        if (vida < 0) {
            vida = 0;
        }
    }

    public boolean consumirCansancio(int cantidad) {

        if (cantidad > cansancio) {
            return false;
        }

        cansancio = cansancio - cantidad;
        return true;
    }

    public void recuperarCansancio(int cantidad) {

        cansancio = cansancio + cantidad;

        if (cansancio > 100) {
            cansancio = 100;
        }
    }

    public void registrarVictoria() {
        victorias++;
    }

    public void registrarDerrota() {
        derrotas++;
    }

    @Override
    public String toString() {
        return nombre;
    }
}