/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Clase abstracta Dispositivo
 * Clase base para todos los dispositivos del sistema agro-tecnológico
 */
public abstract class Dispositivo implements Comparable<Dispositivo> {
    // Atributos protegidos para herencia
    protected String id;
    protected String nombre;
    protected String fabricante;
    protected double consumoElectrico; // en watts
    protected boolean activo;
    protected String ubicacion;
    
    // Constructor
    public Dispositivo(String id, String nombre, String fabricante, double consumoElectrico, String ubicacion) {
        this.id = id;
        this.nombre = nombre;
        this.fabricante = fabricante;
        this.consumoElectrico = consumoElectrico;
        this.ubicacion = ubicacion;
        this.activo = true;
    }
    
    // Métodos abstractos que deben implementar las subclases
    public abstract String getTipoDispositivo();
    public abstract String obtenerEstado();
    public abstract void inicializar();
    
    // Getters y Setters
    public String getId() {
        return id;
    }
    
    public String getNombre() {
        return nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    public String getFabricante() {
        return fabricante;
    }
    
    public double getConsumoElectrico() {
        return consumoElectrico;
    }
    
    public void setConsumoElectrico(double consumoElectrico) {
        this.consumoElectrico = consumoElectrico;
    }
    
    public boolean isActivo() {
        return activo;
    }
    
    public void setActivo(boolean activo) {
        this.activo = activo;
    }
    
    public String getUbicacion() {
        return ubicacion;
    }
    
    public void setUbicacion(String ubicacion) {
        this.ubicacion = ubicacion;
    }
    
    // Implementación de Comparable para ordenamiento por consumo eléctrico
    @Override
    public int compareTo(Dispositivo otro) {
        return Double.compare(this.consumoElectrico, otro.consumoElectrico);
    }
    
    // Override de equals para comparación por ID
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Dispositivo that = (Dispositivo) obj;
        return id.equals(that.id);
    }
    
    @Override
    public int hashCode() {
        return id.hashCode();
    }
    
    // Override de toString para representación en cadena
    @Override
    public String toString() {
        return String.format("ID: %s | Nombre: %s | Tipo: %s | Fabricante: %s | Consumo: %.2fW | Ubicación: %s | Estado: %s",
                id, nombre, getTipoDispositivo(), fabricante, consumoElectrico, ubicacion, 
                activo ? "Activo" : "Inactivo");
    }
}