public abstract class Vehiculo {

    public Vehiculo(String patente, String marca, double velocidadActual) {
        this.patente = patente;
        this.marca = marca;
        this.velocidadActual = velocidadActual;
    }

    private String patente;
    private String marca;
    private double velocidadActual;

    public abstract boolean comprobarExcesoVelocidad();

    public String getPatente() {
        return patente;
    }

    public String getMarca() {
        return marca;
    }

    public double getVelocidadActual() {
        return velocidadActual;
    }
}