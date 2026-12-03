import java.util.ArrayList;
import java.util.List;

public class EstacionMeteorologica {
    private String nombreEstacion;
    private List<Sensor> sensores;

    public EstacionMeteorologica(String nombreEstacion) {
        this.nombreEstacion = nombreEstacion;
        this.sensores = new ArrayList<>();
    }

    public void agregarSensor(Sensor sensor) {
        if (sensor != null) {
            sensores.add(sensor);
        }
    }

    public void generarReporteClimatico() {
        System.out.println("=== Reporte Climático: " + nombreEstacion + " ===");
        for (Sensor s : sensores) {
            double lectura = s.obtenerLectura();
            String unidad = obtenerUnidad(s.getTipo());
            System.out.println("Sensor [" + s.getTipo() + "] -> Lectura: " + lectura + " " + unidad);
        }
    }

    private String obtenerUnidad(String tipo) {
        switch (tipo.toLowerCase()) {
            case "temperatura":
                return "°C";
            case "humedad":
                return "%";
            case "presion":
                return "hPa";
            default:
                return "u";
        }
    }
}