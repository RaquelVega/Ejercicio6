/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Clase Principal
 * Driver program que demuestra el uso de interfaces y polimorfismo
 * en el sistema de gestión agro-tecnológica
 */
public class Principal {
    
    public static void main(String[] args) {
        try {
            // Crear y ejecutar el sistema
            GestorDispositivos gestor = new GestorDispositivos();
            
            // Demostrar polimorfismo antes de iniciar el menú interactivo
            demostrarPolimorfismo(gestor);
            
            // Iniciar aplicación interactiva
            gestor.iniciar();
            
        } catch (Exception e) {
            System.err.println("Error inesperado en el sistema: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    // 🔹 Método auxiliar para reemplazar String.repeat() (compatible con Java 8)
    private static String repeat(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(s);
        }
        return sb.toString();
    }
    
    /**
     * Método que demuestra el uso de polimorfismo e interfaces
     * Ejecuta operaciones polimórficas sin conocer el tipo específico de dispositivo
     */
    private static void demostrarPolimorfismo(GestorDispositivos gestor) {
        System.out.println("\n" + repeat("=", 70));
        System.out.println("         DEMOSTRACIÓN DE POLIMORFISMO E INTERFACES");
        System.out.println(repeat("=", 70));
        
        // Obtener catálogo para demostración
        java.util.List<Dispositivo> dispositivos = gestor.getCatalogoDispositivos();
        
        System.out.println("\n DEMOSTRANDO POLIMORFISMO CON INTERFACES:");
        System.out.println(repeat("-", 50));
        
        // Demostrar polimorfismo con interfaz Medible
        System.out.println("\n Ejecutando mediciones polimórficas:");
        for (Dispositivo dispositivo : dispositivos) {
            if (dispositivo instanceof Medible) {
                Medible medible = (Medible) dispositivo;
                System.out.println("• " + dispositivo.getNombre() + " (" + dispositivo.getTipoDispositivo() + "):");
                System.out.println("  Tipo de medición: " + medible.getTipoMedicion());
                System.out.println("  Resultado: " + medible.realizarMedicion());
            }
        }
        
        // Demostrar polimorfismo con interfaz Accionable
        System.out.println("\n Ejecutando acciones polimórficas:");
        for (Dispositivo dispositivo : dispositivos) {
            if (dispositivo instanceof Accionable) {
                Accionable accionable = (Accionable) dispositivo;
                System.out.println("• " + dispositivo.getNombre() + " (" + dispositivo.getTipoDispositivo() + "):");
                System.out.println("  Tipo de acción: " + accionable.getTipoAccion());
                boolean resultado = accionable.ejecutarAccion();
                System.out.println("  Estado: " + (resultado ? "✓ Ejecutada" : "✗ Falló"));
            }
        }
        
        // Demostrar polimorfismo con interfaz Registrable
        System.out.println("\n Verificando capacidades de registro:");
        for (Dispositivo dispositivo : dispositivos) {
            if (dispositivo instanceof Registrable) {
                Registrable registrable = (Registrable) dispositivo;
                System.out.println("• " + dispositivo.getNombre() + ":");
                System.out.println("  Capacidad: " + registrable.getCapacidadAlmacenamiento() + "MB");
                System.out.println("  Puede registrar: " + (registrable.puedeRegistrar() ? "Sí" : "No"));
            }
        }
        
        // Demostrar polimorfismo con método toString() heredado
        System.out.println("\n Demostrando polimorfismo con toString():");
        for (int i = 0; i < Math.min(3, dispositivos.size()); i++) {
            Dispositivo dispositivo = dispositivos.get(i);
            System.out.println((i + 1) + ". " + dispositivo.toString());
        }
        
        // Demostrar uso de Comparable para ordenamiento
        System.out.println("\n Demostrando ordenamiento con Comparable:");
        java.util.List<Dispositivo> dispositivosOrdenados = new java.util.ArrayList<>(dispositivos);
        java.util.Collections.sort(dispositivosOrdenados);
        
        System.out.println("Dispositivos ordenados por consumo eléctrico (menor a mayor):");
        for (int i = 0; i < Math.min(5, dispositivosOrdenados.size()); i++) {
            Dispositivo d = dispositivosOrdenados.get(i);
            System.out.printf("  %d. %s - %.2fW%n", i + 1, d.getNombre(), d.getConsumoElectrico());
        }
        
        System.out.println("\n" + repeat("=", 70));
        System.out.println("   DEMOSTRACIÓN COMPLETADA - Iniciando menú interactivo...");
        System.out.println(repeat("=", 70));
        
        // Pausa para que el usuario pueda ver la demostración
        System.out.print("\nPresione Enter para continuar al menú principal...");
        try {
            System.in.read();
        } catch (java.io.IOException e) {
            // Ignorar excepción
        }
    }
    
    /**
     * Método auxiliar que demuestra la extensibilidad del sistema
     * Muestra cómo agregar nuevos dispositivos sin modificar código existente
     */
    @SuppressWarnings("unused")
    private static void demostrarExtensibilidad() {
        System.out.println("\n DEMOSTRANDO EXTENSIBILIDAD DEL SISTEMA:");
        System.out.println("El sistema puede agregar nuevos tipos de dispositivos");
        System.out.println("implementando las interfaces Medible, Accionable y/o Registrable");
        System.out.println("sin necesidad de modificar el código de orquestación existente.");
    }
}