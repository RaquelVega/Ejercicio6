import java.util.*;

public class GestorDispositivos {
    private List<Dispositivo> catalogoDispositivos;
    private VistaDispositivos vista;
    private Scanner scanner;
    private boolean ejecutandose;

    public GestorDispositivos() {
        this.catalogoDispositivos = new ArrayList<>();
        this.vista = new VistaDispositivos();
        this.scanner = new Scanner(System.in);
        this.ejecutandose = false;
        inicializarCatalogo();
    }

    private void inicializarCatalogo() {
        catalogoDispositivos.add(new SensorSuelo("SS001", "Sensor Humedad Norte", "AgroTech", 15.5, "Parcela A1", "Capacitivo"));
        catalogoDispositivos.add(new SensorSuelo("SS002", "Sensor pH Centro", "SoilMaster", 12.3, "Parcela B2", "Electroquímico"));
        catalogoDispositivos.add(new SensorSuelo("SS003", "Sensor Multiparámetro Sur", "FarmSense", 18.7, "Parcela C3", "Híbrido"));

        catalogoDispositivos.add(new EstacionMeteorologica("EM001", "Estación Central", "WeatherPro", 45.2, "Centro de Control"));
        catalogoDispositivos.add(new EstacionMeteorologica("EM002", "Estación Norte", "ClimaTech", 42.8, "Sector Norte"));

        catalogoDispositivos.add(new DronRiego("DR001", "Dron Riego Alpha", "AeroCrop", 85.6, "Hangar 1", 25.0, "Aspersión fina"));
        catalogoDispositivos.add(new DronRiego("DR002", "Dron Riego Beta", "SkyFarm", 78.3, "Hangar 2", 30.0, "Goteo aéreo"));
        catalogoDispositivos.add(new DronRiego("DR003", "Dron Riego Gamma", "AgroDrone", 92.1, "Hangar 1", 20.0, "Nebulización"));

        catalogoDispositivos.add(new DronMonitoreo("DM001", "Dron Monitor X1", "VisionCrop", 65.4, "Torre de Control", "Multiespectral", 24));
        catalogoDispositivos.add(new DronMonitoreo("DM002", "Dron Monitor Y2", "AgroVision", 58.9, "Base Móvil", "Térmica", 18));
        catalogoDispositivos.add(new DronMonitoreo("DM003", "Dron Monitor Z3", "CropScan", 71.2, "Torre de Control", "RGB+NIR", 32));

        vista.mostrarMensajeInfo("Catálogo inicializado con " + catalogoDispositivos.size() + " dispositivos");
    }

    public void iniciar() {
        ejecutandose = true;
        vista.mostrarMensajeBienvenida();

        while (ejecutandose) {
            vista.mostrarMenuPrincipal();
            int opcion = obtenerEleccionUsuario();
            manejarEleccionMenu(opcion);
        }

        vista.mostrarMensajeDespedida();
        scanner.close();
    }

    private int obtenerEleccionUsuario() {
        try {
            return scanner.nextInt();
        } catch (InputMismatchException e) {
            scanner.nextLine(); // limpiar buffer
            return -1;
        }
    }

    private void manejarEleccionMenu(int opcion) {
        scanner.nextLine(); // consumir salto de línea
        switch (opcion) {
            case 1: listarTodosLosEquipos(); break;
            case 2: buscarEquipoPorId(); break;
            case 3: buscarEquipoPorNombre(); break;
            case 4: ordenarPorConsumoElectrico(); break;
            case 5: ejecutarMedicionesDisponibles(); break;
            case 6: ejecutarAccionesDisponibles(); break;
            case 7: mostrarRegistrosDatos(); break;
            case 8: mostrarEstadisticasSistema(); break;
            case 0: ejecutandose = false; break;
            default: vista.mostrarMensajeError("Opción no válida. Intente nuevamente.");
        }
        if (ejecutandose && opcion >= 0 && opcion <= 8) {
            vista.pausarParaUsuario();
        }
    }

    private void listarTodosLosEquipos() {
        vista.mostrarListaDispositivos(catalogoDispositivos, "Catálogo completo de dispositivos");
    }

    private void buscarEquipoPorId() {
        System.out.print("Ingrese el ID del equipo: ");
        String id = scanner.nextLine().trim();

        Dispositivo encontrado = null;
        for (Dispositivo d : catalogoDispositivos) {
            if (d.getId().equalsIgnoreCase(id)) {
                encontrado = d;
                break;
            }
        }

        if (encontrado != null) {
            vista.mostrarMensajeExito("Equipo encontrado:");
            vista.mostrarDispositivo(encontrado);
        } else {
            vista.mostrarMensajeError("No se encontró ningún equipo con ID: " + id);
        }
    }

    private void buscarEquipoPorNombre() {
        System.out.print("Ingrese el nombre del equipo (búsqueda parcial): ");
        String nombre = scanner.nextLine().trim().toLowerCase();
        List<Dispositivo> encontrados = new ArrayList<>();
        for (Dispositivo d : catalogoDispositivos) {
            if (d.getNombre().toLowerCase().contains(nombre)) {
                encontrados.add(d);
            }
        }
        if (!encontrados.isEmpty()) {
            vista.mostrarListaDispositivos(encontrados, "Resultados de búsqueda por nombre");
        } else {
            vista.mostrarMensajeError("No se encontraron equipos que contengan: " + nombre);
        }
    }

    private void ordenarPorConsumoElectrico() {
        List<Dispositivo> ordenados = new ArrayList<>(catalogoDispositivos);
        Collections.sort(ordenados);
        vista.mostrarListaDispositivos(ordenados, "Dispositivos ordenados por consumo eléctrico");
    }

    private void ejecutarMedicionesDisponibles() {
        List<Dispositivo> medibles = new ArrayList<>();
        for (Dispositivo d : catalogoDispositivos) {
            if (d instanceof Medible) medibles.add(d);
        }
        if (medibles.isEmpty()) {
            vista.mostrarMensajeError("No hay dispositivos con capacidad de medición disponibles");
            return;
        }
        vista.mostrarMensajeInfo("Ejecutando mediciones...");
        for (Dispositivo d : medibles) {
            if (d.isActivo()) {
                Medible m = (Medible) d;
                vista.mostrarResultadoMedicion(d.getNombre(), m.realizarMedicion());
            }
        }
    }

    private void ejecutarAccionesDisponibles() {
        List<Dispositivo> accionables = new ArrayList<>();
        for (Dispositivo d : catalogoDispositivos) {
            if (d instanceof Accionable) accionables.add(d);
        }
        if (accionables.isEmpty()) {
            vista.mostrarMensajeError("No hay dispositivos con capacidad de acción disponibles");
            return;
        }
        vista.mostrarMensajeInfo("Ejecutando acciones...");
        for (Dispositivo d : accionables) {
            if (d.isActivo()) {
                Accionable a = (Accionable) d;
                vista.mostrarResultadoAccion(d.getNombre(), a.ejecutarAccion());
            }
        }
    }

    private void mostrarRegistrosDatos() {
        List<Dispositivo> registrables = new ArrayList<>();
        for (Dispositivo d : catalogoDispositivos) {
            if (d instanceof Registrable) registrables.add(d);
        }
        if (registrables.isEmpty()) {
            vista.mostrarMensajeError("No hay dispositivos con capacidad de registro disponibles");
            return;
        }

        String linea = new String(new char[60]).replace("\0", "=");
        System.out.println("\n" + linea);
        System.out.println("         REGISTROS DE DATOS DEL SISTEMA");
        System.out.println(linea);

        for (Dispositivo d : registrables) {
            Registrable r = (Registrable) d;
            System.out.println("\n " + d.getNombre() + " (" + d.getId() + "):");
            System.out.println("   Últimos datos: " + r.obtenerUltimosDatos());
            System.out.println("   Capacidad: " + r.getCapacidadAlmacenamiento() + "MB");
            System.out.println("   Estado: " + (r.puedeRegistrar() ? "Disponible" : "No disponible"));
        }
    }

    private void mostrarEstadisticasSistema() {
        int total = catalogoDispositivos.size();
        int activos = 0;
        double consumoTotal = 0;
        int conMedicion = 0, conAccion = 0, conRegistro = 0;

        for (Dispositivo d : catalogoDispositivos) {
            if (d.isActivo()) activos++;
            consumoTotal += d.getConsumoElectrico();
            if (d instanceof Medible) conMedicion++;
            if (d instanceof Accionable) conAccion++;
            if (d instanceof Registrable) conRegistro++;
        }

        int inactivos = total - activos;
        vista.mostrarEstadisticas(total, activos, inactivos, consumoTotal, conMedicion, conAccion, conRegistro);
    }

    public void agregarDispositivo(Dispositivo dispositivo) {
        if (!catalogoDispositivos.contains(dispositivo)) {
            catalogoDispositivos.add(dispositivo);
            vista.mostrarMensajeExito("Dispositivo agregado: " + dispositivo.getNombre());
        } else {
            vista.mostrarMensajeError("El dispositivo ya existe en el catálogo");
        }
    }

    public List<Dispositivo> getCatalogoDispositivos() {
        return new ArrayList<>(catalogoDispositivos);
    }

    public int getTotalDispositivos() {
        return catalogoDispositivos.size();
    }
}
