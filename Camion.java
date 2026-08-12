public class Camion extends Vehiculo {

    public Camion(String patente, String marca, double velocidadActual) {
        super(patente, marca, velocidadActual);
    }

    @Override
    public boolean comprobarExcesoVelocidad() {
        // TODO Auto-generated method stub
        return this.getVelocidadActual() >90;
    }
}