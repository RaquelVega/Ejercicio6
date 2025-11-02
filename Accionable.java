/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Interfaz Accionable
 * Define el contrato para dispositivos que pueden ejecutar acciones
 */
public interface Accionable {
    /**
     * Ejecuta la acción principal del dispositivo
     * @return boolean indicando si la acción fue exitosa
     */
    boolean ejecutarAccion();
    
    /**
     * Detiene la acción en curso
     * @return boolean indicando si se detuvo correctamente
     */
    boolean detenerAccion();
    
    /**
     * Obtiene el tipo de acción que puede realizar
     * @return String con el tipo de acción
     */
    String getTipoAccion();
    
    /**
     * Verifica si el dispositivo está ejecutando una acción
     * @return boolean indicando el estado de acción
     */
    boolean estaEjecutandoAccion();
}