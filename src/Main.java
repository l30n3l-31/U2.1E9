public class Main {
    public static void main(String[] args) {
        EstacionMeteorologica estacion = new EstacionMeteorologica("Estación Valle de Uco");
        estacion.agregarSensor(new Sensor("Temperatura"));
        estacion.agregarSensor(new Sensor("Humedad"));
        estacion.agregarSensor(new Sensor("Presion"));

        estacion.generarReporteClimatico();
    }
}