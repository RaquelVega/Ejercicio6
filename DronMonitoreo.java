/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Clase DronMonitoreo
 * Representa un dron de monitoreo que puede medir y registrar
 */
public class DronMonitoreo extends Dispositivo implements Medible, Registrable {
    private String tipoCamara;
    private double altitudVuelo;
    private int resolucionImagen;
    private boolean capturandoImagenes;
    private int capacidadAlmacenamiento;
    private String ultimosDatos;
    private String ultimaImagen;
    
    public DronMonitoreo(String id, String nombre, String fabricante, double consumoElectrico, 
                        String ubicacion, String tipoCamara, int resolucionImagen) {
        super(id, nombre, fabricante, consumoElectrico, ubicacion);
        this.tipoCamara = tipoCamara;
        this.resolucionImagen = resolucionImagen;
        this.capacidadAlmacenamiento = 2048; // MB para imágenes
        this.ultimosDatos = "";
        this.capturandoImagenes = false;
        inicializar();
    }
    
    @Override
    public void inicializar() {
        this.altitudVuelo = 50.0 + Math.random() * 100.0; // 50-150m
        this.ultimaImagen = "imagen_inicial_" + System.currentTimeMillis() + ".jpg";
        this.ultimosDatos = "Dron de monitoreo inicializado. Cámara calibrada";
    }
    
    @Override
    public String getTipoDispositivo() {
        return "Dron de Monitoreo";
    }
    
    @Override
    public String obtenerEstado() {
        return String.format("Cámara: %s | Resolución: %dMP | Altitud: %.1fm | Captura: %s", 
                           tipoCamara, resolucionImagen, altitudVuelo,
                           capturandoImagenes ? "Activa" : "Inactiva");
    }
    
    // Implementación de Medible
    @Override
    public String realizarMedicion() {
        capturandoImagenes = true;
        altitudVuelo = 50.0 + Math.random() * 100.0;
        ultimaImagen = "imagen_" + System.currentTimeMillis() + ".jpg";
        
        // Simular análisis de imagen multiespectral
        double indiceSalud = Math.random() * 100;
        double cobertura = Math.random() * 100;
        
        String medicion = String.format("Índice de salud: %.1f%%, Cobertura: %.1f%%, Imagen: %s", 
                                      indiceSalud, cobertura, ultimaImagen);
        registrarDatos(medicion);
        capturandoImagenes = false;
        return medicion;
    }
    
    @Override
    public String getTipoMedicion() {
        return "Análisis multiespectral de cultivos";
    }
    
    @Override
    public String getUnidadMedida() {
        return "% (índices), píxeles (resolución)";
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
        return activo && capacidadAlmacenamiento > 100; // Necesita espacio para imágenes
    }
    
    // Métodos específicos
    public void cambiarAltitud(double nuevaAltitud) {
        if (nuevaAltitud >= 30.0 && nuevaAltitud <= 200.0) {
            this.altitudVuelo = nuevaAltitud;
            registrarDatos("Altitud cambiada a " + nuevaAltitud + "m");
        }
    }
    
    public String capturarImagenEmergencia() {
        String imagenEmergencia = "emergencia_" + System.currentTimeMillis() + ".jpg";
        registrarDatos("Imagen de emergencia capturada: " + imagenEmergencia);
        return imagenEmergencia;
    }
    
    // Getters y Setters completos
    public String getTipoCamara() {
        return tipoCamara;
    }
    
    public void setTipoCamara(String tipoCamara) {
        this.tipoCamara = tipoCamara;
    }
    
    public double getAltitudVuelo() {
        return altitudVuelo;
    }
    
    public void setAltitudVuelo(double altitudVuelo) {
        this.altitudVuelo = altitudVuelo;
    }
    
    public int getResolucionImagen() {
        return resolucionImagen;
    }
    
    public void setResolucionImagen(int resolucionImagen) {
        this.resolucionImagen = resolucionImagen;
    }
    
    public boolean isCapturandoImagenes() {
        return capturandoImagenes;
    }
    
    public void setCapturandoImagenes(boolean capturandoImagenes) {
        this.capturandoImagenes = capturandoImagenes;
    }
    
    public void setCapacidadAlmacenamiento(int capacidadAlmacenamiento) {
        this.capacidadAlmacenamiento = capacidadAlmacenamiento;
    }
    
    public void setUltimosDatos(String ultimosDatos) {
        this.ultimosDatos = ultimosDatos;
    }
    
    public String getUltimaImagen() {
        return ultimaImagen;
    }
    
    public void setUltimaImagen(String ultimaImagen) {
        this.ultimaImagen = ultimaImagen;
    }
}