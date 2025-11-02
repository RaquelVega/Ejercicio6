/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Interfaz Registrable
 * Define el contrato para dispositivos que pueden registrar datos
 */
public interface Registrable {
    /**
     * Registra datos en el sistema
     * @param datos String con los datos a registrar
     * @return boolean indicando si el registro fue exitoso
     */
    boolean registrarDatos(String datos);
    
    /**
     * Obtiene los últimos datos registrados
     * @return String con los datos más recientes
     */
    String obtenerUltimosDatos();
    
    /**
     * Obtiene la capacidad de almacenamiento del dispositivo
     * @return int con la capacidad en MB
     */
    int getCapacidadAlmacenamiento();
    
    /**
     * Verifica si el dispositivo puede registrar más datos
     * @return boolean indicando disponibilidad de espacio
     */
    boolean puedeRegistrar();
}