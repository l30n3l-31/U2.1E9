import java.util.Random;

public class Sensor {
    private String tipo;
    private Random random;

    public Sensor(String tipo) {
        this.tipo = tipo;
        this.random = new Random();
    }

    public String getTipo() {
        return tipo;
    }

    public double obtenerLectura() {
        switch (tipo.toLowerCase()) {
            case "temperatura":
                return Math.round((10.0 + random.nextDouble() * 25.0) * 10.0) / 10.0;
            case "humedad":
                return Math.round((30.0 + random.nextDouble() * 60.0) * 10.0) / 10.0;
            case "presion":
                return Math.round((990.0 + random.nextDouble() * 35.0) * 10.0) / 10.0;
            default:
                return Math.round(random.nextDouble() * 100.0 * 10.0) / 10.0;
        }
    }
}