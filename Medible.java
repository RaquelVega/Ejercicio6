/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Interfaz Medible
 * Define el contrato para dispositivos que pueden realizar mediciones
 */
public interface Medible {
    /**
     * Realiza una medición específica del dispositivo
     * @return String con el resultado de la medición
     */
    String realizarMedicion();
    
    /**
     * Obtiene el tipo de medición que realiza el dispositivo
     * @return String con el tipo de medición
     */
    String getTipoMedicion();
    
    /**
     * Obtiene la unidad de medida utilizada
     * @return String con la unidad de medida
     */
    String getUnidadMedida();
}