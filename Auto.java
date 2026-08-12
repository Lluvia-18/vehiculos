public class Auto extends Vehiculo {

    public Auto(String patente, String marca, double velocidadActual) {
        super(patente, marca, velocidadActual);
    }

    @Override
    public boolean comprobarExcesoVelocidad() {
        // TODO Auto-generated method stub
        return this.getVelocidadActual() > 120;
    }

}