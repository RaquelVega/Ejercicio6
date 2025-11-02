/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Clase SensorSuelo
 * Representa un sensor de suelo que puede medir y registrar datos
 */
public class SensorSuelo extends Dispositivo implements Medible, Registrable {
    private String tipoSensor;
    private double nivelHumedad;
    private double nivelPH;
    private int capacidadAlmacenamiento;
    private String ultimosDatos;
    
    public SensorSuelo(String id, String nombre, String fabricante, double consumoElectrico, 
                      String ubicacion, String tipoSensor) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.tipoSensor = tipoSensor;
        this.capacidadAlmacenamiento = 512; // MB
        this.ultimosDatos = "";
        inicializar();
    }
    
    @Override
    public void inicializar() {
        this.nivelHumedad = Math.random() * 100;
        this.nivelPH = 6.0 + Math.random() * 2.0; // pH entre 6.0 y 8.0
        this.ultimosDatos = "Sensor inicializado correctamente";
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Sensor de Suelo";
    }
    
    @Override
    public String obtenerEstado() {
        return String.format("Humedad: %.1f%% | pH: %.2f | Tipo: %s", 
                           nivelHumedad, nivelPH, tipoSensor);
    }
    
    // Implementación de Medible
    @Override
    public String realizarMedicion() {
        nivelHumedad = Math.random() * 100;
        nivelPH = 6.0 + Math.random() * 2.0;
        String medicion = String.format("Humedad: %.1f%%, pH: %.2f", nivelHumedad, nivelPH);
        registrarDatos(medicion);
        return medicion;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Humedad del suelo y pH";
    }
    
    @Override
    public String getUnidadMedida() {
        return "% (humedad), pH (acidez)";
    }
    
    // Implementación de Registrable
    @Override
    public boolean registrarDatos(String datos) {
        if (puedeRegistrar()) {
            this.ultimosDatos = java.time.LocalDateTime.now() + ": " + datos;
            return true;
        }
        return false;
    }
    
    @Override
    public String obtenerUltimosDatos() {
        return ultimosDatos;
    }
    
    @Override
    public int getCapacidadAlmacenamiento() {
        return capacidadAlmacenamiento;
    }
    
    @Override
    public boolean puedeRegistrar() {
        return activo && capacidadAlmacenamiento > 0;
    }
    
    // Getters y Setters completos
    public String getTipoSensor() {
        return tipoSensor;
    }
    
    public void setTipoSensor(String tipoSensor) {
        this.tipoSensor = tipoSensor;
    }
    
    public double getNivelHumedad() {
        return nivelHumedad;
    }
    
    public void setNivelHumedad(double nivelHumedad) {
        this.nivelHumedad = nivelHumedad;
    }
    
    public double getNivelPH() {
        return nivelPH;
    }
    
    public void setNivelPH(double nivelPH) {
        this.nivelPH = nivelPH;
    }
    
    public void setCapacidadAlmacenamiento(int capacidadAlmacenamiento) {
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
    }
    
    public void setUltimosDatos(String ultimosDatos) {
        this.ultimosDatos = ultimosDatos;
    }
}