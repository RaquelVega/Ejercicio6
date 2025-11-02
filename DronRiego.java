/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Clase DronRiego
 * Representa un dron de riego que puede accionar y registrar
 */
public class DronRiego extends Dispositivo implements Accionable, Registrable {
    private double capacidadTanque;
    private double nivelAgua;
    private String tipoRociado;
    private boolean enVuelo;
    private boolean ejecutandoAccion;
    private int capacidadAlmacenamiento;
    private String ultimosDatos;
    
    public DronRiego(String id, String nombre, String fabricante, double consumoElectrico, 
                    String ubicacion, double capacidadTanque, String tipoRociado) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.capacidadTanque = capacidadTanque;
        this.tipoRociado = tipoRociado;
        this.capacidadAlmacenamiento = 256; // MB
        this.ultimosDatos = "";
        this.enVuelo = false;
        this.ejecutandoAccion = false;
        inicializar();
    }
    
    @Override
    public void inicializar() {
        this.nivelAgua = capacidadTanque * 0.8; // 80% lleno inicialmente
        this.ultimosDatos = "Dron de riego inicializado y listo para operación";
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Dron de Riego";
    }
    
    @Override
    public String obtenerEstado() {
        return String.format("Tanque: %.1f/%.1fL | Tipo: %s | Vuelo: %s | Riego: %s", 
                           nivelAgua, capacidadTanque, tipoRociado,
                           enVuelo ? "En vuelo" : "En tierra",
                           ejecutandoAccion ? "Activo" : "Inactivo");
    }
    
    // Implementación de Accionable
    @Override
    public boolean ejecutarAccion() {
        if (!ejecutandoAccion && activo && nivelAgua > 0) {
            enVuelo = true;
            ejecutandoAccion = true;
            // Simular consumo de agua durante el riego
            nivelAgua = Math.max(0, nivelAgua - (Math.random() * 5 + 2)); // Consume 2-7L
            registrarDatos(String.format("Riego ejecutado. Agua restante: %.1fL", nivelAgua));
            return true;
        }
        return false;
    }
    
    @Override
    public boolean detenerAccion() {
        if (ejecutandoAccion) {
            enVuelo = false;
            ejecutandoAccion = false;
            registrarDatos("Operación de riego detenida. Dron aterrizado");
            return true;
        }
        return false;
    }
    
    @Override
    public String getTipoAccion() {
        return "Riego aéreo de parcelas";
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
    
    // Métodos específicos
    public void recargarAgua() {
        this.nivelAgua = capacidadTanque;
        registrarDatos("Tanque de agua recargado completamente");
    }
    
    public boolean necesitaRecarga() {
        return nivelAgua < (capacidadTanque * 0.2); // Menos del 20%
    }
    
    // Getters y Setters completos
    public double getCapacidadTanque() {
        return capacidadTanque;
    }
    
    public void setCapacidadTanque(double capacidadTanque) {
        this.capacidadTanque = capacidadTanque;
    }
    
    public double getNivelAgua() {
        return nivelAgua;
    }
    
    public void setNivelAgua(double nivelAgua) {
        this.nivelAgua = nivelAgua;
    }
    
    public String getTipoRociado() {
        return tipoRociado;
    }
    
    public void setTipoRociado(String tipoRociado) {
        this.tipoRociado = tipoRociado;
    }
    
    public boolean isEnVuelo() {
        return enVuelo;
    }
    
    public void setEnVuelo(boolean enVuelo) {
        this.enVuelo = enVuelo;
    }
    
    public void setEjecutandoAccion(boolean ejecutandoAccion) {
        this.ejecutandoAccion = ejecutandoAccion;
    }
    
    public void setCapacidadAlmacenamiento(int capacidadAlmacenamiento) {
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
    }
    
    public void setUltimosDatos(String ultimosDatos) {
        this.ultimosDatos = ultimosDatos;
    }
}