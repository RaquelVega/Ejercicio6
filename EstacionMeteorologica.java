/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Clase EstacionMeteorologica
 * Representa una estación meteorológica que puede medir, accionar y registrar
 */
public class EstacionMeteorologica extends Dispositivo implements Medible, Accionable, Registrable {
    private double temperatura;
    private double humedad;
    private double velocidadViento;
    private boolean sistemaRiegoActivo;
    private int capacidadAlmacenamiento;
    private String ultimosDatos;
    private boolean ejecutandoAccion;
    
    public EstacionMeteorologica(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.capacidadAlmacenamiento = 1024; // MB
        this.ultimosDatos = "";
        this.sistemaRiegoActivo = false;
        this.ejecutandoAccion = false;
        inicializar();
    }
    
    @Override
    public void inicializar() {
        this.temperatura = 20.0 + Math.random() * 15.0; // 20-35°C
        this.humedad = Math.random() * 100;
        this.velocidadViento = Math.random() * 30.0; // 0-30 km/h
        this.ultimosDatos = "Estación meteorológica inicializada";
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Estación Meteorológica";
    }
    
    @Override
    public String obtenerEstado() {
        return String.format("Temp: %.1f°C | Humedad: %.1f%% | Viento: %.1fkm/h | Riego: %s", 
                           temperatura, humedad, velocidadViento, 
                           sistemaRiegoActivo ? "Activo" : "Inactivo");
    }
    
    // Implementación de Medible
    @Override
    public String realizarMedicion() {
        temperatura = 20.0 + Math.random() * 15.0;
        humedad = Math.random() * 100;
        velocidadViento = Math.random() * 30.0;
        String medicion = String.format("Temp: %.1f°C, Humedad: %.1f%%, Viento: %.1fkm/h", 
                                      temperatura, humedad, velocidadViento);
        registrarDatos(medicion);
        return medicion;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Condiciones meteorológicas";
    }
    
    @Override
    public String getUnidadMedida() {
        return "°C, %, km/h";
    }
    
    // Implementación de Accionable
    @Override
    public boolean ejecutarAccion() {
        if (!ejecutandoAccion && activo) {
            sistemaRiegoActivo = true;
            ejecutandoAccion = true;
            registrarDatos("Sistema de riego activado automáticamente");
            return true;
        }
        return false;
    }
    
    @Override
    public boolean detenerAccion() {
        if (ejecutandoAccion) {
            sistemaRiegoActivo = false;
            ejecutandoAccion = false;
            registrarDatos("Sistema de riego desactivado");
            return true;
        }
        return false;
    }
    
    @Override
    public String getTipoAccion() {
        return "Control de sistema de riego";
    }
    
    @Override
    public boolean estaEjecutandoAccion() {
        return ejecutandoAccion;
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
    public double getTemperatura() {
        return temperatura;
    }
    
    public void setTemperatura(double temperatura) {
        this.temperatura = temperatura;
    }
    
    public double getHumedad() {
        return humedad;
    }
    
    public void setHumedad(double humedad) {
        this.humedad = humedad;
    }
    
    public double getVelocidadViento() {
        return velocidadViento;
    }
    
    public void setVelocidadViento(double velocidadViento) {
        this.velocidadViento = velocidadViento;
    }
    
    public boolean isSistemaRiegoActivo() {
        return sistemaRiegoActivo;
    }
    
    public void setSistemaRiegoActivo(boolean sistemaRiegoActivo) {
        this.sistemaRiegoActivo = sistemaRiegoActivo;
    }
    
    public void setCapacidadAlmacenamiento(int capacidadAlmacenamiento) {
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
    }
    
    public void setUltimosDatos(String ultimosDatos) {
        this.ultimosDatos = ultimosDatos;
    }
    
    public void setEjecutandoAccion(boolean ejecutandoAccion) {
        this.ejecutandoAccion = ejecutandoAccion;
    }
}