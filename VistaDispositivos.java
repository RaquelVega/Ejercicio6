/**
 * Universidad del Valle de Guatemala
 * CC2008 - Programación Orientada a Objetos
 * Ejercicio 6 - Interfaces
 * 
 * Clase VistaDispositivos
 * Maneja la interfaz de usuario del sistema
 */
public class VistaDispositivos {
    
    // 🔹 Método auxiliar para reemplazar String.repeat() (compatible con Java 8)
    private String repeat(String s, int n) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(s);
        }
        return sb.toString();
    }

    public void mostrarMensajeBienvenida() {
        System.out.println(repeat("=", 60));
        System.out.println("    SISTEMA DE GESTIÓN AGRO-TECNOLÓGICA");
        System.out.println("    Universidad del Valle de Guatemala");
        System.out.println(repeat("=", 60));
        System.out.println("Bienvenido al sistema de gestión de dispositivos");
        System.out.println("de la cooperativa agro-tecnológica.");
        System.out.println();
    }
    
    public void mostrarMenuPrincipal() {
        System.out.println("\n" + repeat("=", 40));
        System.out.println("           MENÚ PRINCIPAL");
        System.out.println(repeat("=", 40));
        System.out.println("1. Listar todos los equipos");
        System.out.println("2. Buscar equipo por ID");
        System.out.println("3. Buscar equipo por nombre");
        System.out.println("4. Ordenar por consumo eléctrico");
        System.out.println("5. Ejecutar mediciones disponibles");
        System.out.println("6. Ejecutar acciones disponibles");
        System.out.println("7. Mostrar registros de datos");
        System.out.println("8. Mostrar estadísticas del sistema");
        System.out.println("0. Salir");
        System.out.println(repeat("=", 40));
        System.out.print("Seleccione una opción: ");
    }
    
    public void mostrarDispositivo(Dispositivo dispositivo) {
        System.out.println("\n" + repeat("-", 80));
        System.out.println(dispositivo.toString());
        System.out.println("Estado detallado: " + dispositivo.obtenerEstado());
        
        // Mostrar capacidades según interfaces implementadas
        if (dispositivo instanceof Medible) {
            Medible medible = (Medible) dispositivo;
            System.out.println("Capacidad de medición: " + medible.getTipoMedicion() + 
                             " (" + medible.getUnidadMedida() + ")");
        }
        
        if (dispositivo instanceof Accionable) {
            Accionable accionable = (Accionable) dispositivo;
            System.out.println("Capacidad de acción: " + accionable.getTipoAccion() + 
                             " (Estado: " + (accionable.estaEjecutandoAccion() ? "Ejecutando" : "Detenido") + ")");
        }
        
        if (dispositivo instanceof Registrable) {
            Registrable registrable = (Registrable) dispositivo;
            System.out.println("Capacidad de registro: " + registrable.getCapacidadAlmacenamiento() + "MB");
        }
        
        System.out.println(repeat("-", 80));
    }
    
    public void mostrarListaDispositivos(java.util.List<Dispositivo> dispositivos, String titulo) {
        System.out.println("\n" + repeat("=", 60));
        System.out.println("  " + titulo.toUpperCase());
        System.out.println(repeat("=", 60));
        
        if (dispositivos.isEmpty()) {
            System.out.println("No hay dispositivos para mostrar.");
            return;
        }
        
        for (int i = 0; i < dispositivos.size(); i++) {
            System.out.printf("%2d. ", i + 1);
            mostrarDispositivo(dispositivos.get(i));
        }
        
        System.out.println("\nTotal de dispositivos: " + dispositivos.size());
    }
    
    public void mostrarMensajeExito(String mensaje) {
        System.out.println("\n✓ ÉXITO: " + mensaje);
    }
    
    public void mostrarMensajeError(String mensaje) {
        System.out.println("\n✗ ERROR: " + mensaje);
    }
    
    public void mostrarMensajeInfo(String mensaje) {
        System.out.println("\nℹ INFO: " + mensaje);
    }
    
    public void mostrarEstadisticas(int totalDispositivos, int activos, int inactivos, 
                                  double consumoTotal, int conMedicion, int conAccion, int conRegistro) {
        System.out.println("\n" + repeat("=", 50));
        System.out.println("         ESTADÍSTICAS DEL SISTEMA");
        System.out.println(repeat("=", 50));
        System.out.println("Total de dispositivos: " + totalDispositivos);
        System.out.println("Dispositivos activos: " + activos);
        System.out.println("Dispositivos inactivos: " + inactivos);
        System.out.println("Consumo eléctrico total: " + String.format("%.2f", consumoTotal) + "W");
        System.out.println("Consumo promedio: " + String.format("%.2f", consumoTotal / totalDispositivos) + "W");
        System.out.println("\nCapacidades disponibles:");
        System.out.println("- Con capacidad de medición: " + conMedicion);
        System.out.println("- Con capacidad de acción: " + conAccion);
        System.out.println("- Con capacidad de registro: " + conRegistro);
        System.out.println(repeat("=", 50));
    }
    
    public void mostrarResultadoMedicion(String dispositivo, String resultado) {
        System.out.println("\nMEDICIÓN REALIZADA:");
        System.out.println("Dispositivo: " + dispositivo);
        System.out.println("Resultado: " + resultado);
    }
    
    public void mostrarResultadoAccion(String dispositivo, boolean exitosa) {
        System.out.println("\n ACCIÓN " + (exitosa ? "EJECUTADA" : "FALLIDA") + ":");
        System.out.println("Dispositivo: " + dispositivo);
        System.out.println("Estado: " + (exitosa ? "Operación completada exitosamente" : "No se pudo ejecutar la acción"));
    }
    
    public void pausarParaUsuario() {
        System.out.print("\nPresione Enter para continuar...");
        try {
            System.in.read();
        } catch (java.io.IOException e) {
            // Ignorar excepción
        }
    }
    
    public void mostrarMensajeDespedida() {
        System.out.println("\n" + repeat("=", 50));
        System.out.println("  Gracias por usar el sistema agro-tecnológico");
        System.out.println("        ¡Hasta la próxima!");
        System.out.println(repeat("=", 50));
    }
}