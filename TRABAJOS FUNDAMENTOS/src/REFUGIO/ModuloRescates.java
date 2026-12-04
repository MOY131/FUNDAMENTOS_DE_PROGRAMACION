package REFUGIO;

public class ModuloRescates {
    public static void registrarNuevoRescate() {
        System.out.println("--- REGISTRO DE NUEVO RESCATE ---");
        if (DatosRefugio.totalAnimales >= DatosRefugio.MAX_ANIMALES) {
            System.out.println("[ERROR] Capacidad máxima alcanzada."); return;
        }
        String rescatista = ValidadorEntradas.leerTextoObligatorio("Nombre de quien rescata: ");
        String nombre = ValidadorEntradas.leerTextoObligatorio("Nombre de la mascota: ");
        int especie = ValidadorEntradas.leerEnteroEnRango("Especie (1:Perro, 2:Gato, 3:Otro): ", 1, 3);
        int edad = ValidadorEntradas.leerEnteroEnRango("Edad estimada (años): ", 0, 30);
        String id = "A-" + String.format("%03d", DatosRefugio.siguienteId++);
        int p = DatosRefugio.totalAnimales;
        DatosRefugio.ids[p] = id; DatosRefugio.nombres[p] = nombre;
        DatosRefugio.especies[p] = especie; DatosRefugio.edades[p] = edad;
        DatosRefugio.rescatistas[p] = rescatista; DatosRefugio.estados[p] = "En Cuarentena";
        DatosRefugio.vacunas[p] = false; DatosRefugio.desparasitados[p] = false;
        DatosRefugio.esterilizados[p] = false; DatosRefugio.requiereCita[p] = false;
        DatosRefugio.motivoCita[p] = "Ninguno";
        DatosRefugio.totalAnimales++;
        System.out.println("[ÉXITO] Mascota registrada con ID: " + id);
    }

    public static void mostrarCatalogoGeneral() {
        System.out.println("--- CATÁLOGO GENERAL ---");
        if (DatosRefugio.totalAnimales == 0) { System.out.println("No hay mascotas registradas."); return; }
        System.out.printf("%-7s %-15s %-10s %-5s %-18s %-18s %-8s %-8s %-10s %-9s%n",
                "ID", "Nombre", "Especie", "Edad", "Rescatista", "Estado", "Vacuna", "Despar.", "Esteril.", "Cita");
        for (int i = 0; i < DatosRefugio.totalAnimales; i++) {
            System.out.printf("%-7s %-15s %-10s %-5d %-18s %-18s %-8s %-8s %-10s %-9s%n",
                    DatosRefugio.ids[i], DatosRefugio.nombres[i],
                    DatosRefugio.obtenerNombreEspecie(DatosRefugio.especies[i]), DatosRefugio.edades[i],
                    DatosRefugio.rescatistas[i], DatosRefugio.estados[i],
                    DatosRefugio.vacunas[i] ? "Sí" : "No", DatosRefugio.desparasitados[i] ? "Sí" : "No",
                    DatosRefugio.esterilizados[i] ? "Sí" : "No", DatosRefugio.requiereCita[i] ? "Pendiente" : "No");
        }
    }

    public static void darDeBajaMascota() {
        if (DatosRefugio.totalAnimales == 0) { System.out.println("No hay mascotas registradas."); return; }
        String busqueda = ValidadorEntradas.leerTextoObligatorio("Ingrese ID o nombre: ");
        int pos = DatosRefugio.buscarPosicionAnimal(busqueda);
        if (pos == -1) { System.out.println("[ERROR] Mascota no encontrada."); return; }
        System.out.println("Encontrada: " + DatosRefugio.nombres[pos] + " (" + DatosRefugio.ids[pos] + ")");
        if (ValidadorEntradas.leerBooleano("¿Confirma la baja? (s/n): ")) DatosRefugio.eliminarAnimal(pos);
        else System.out.println("[CANCELADO] Sin cambios.");
    }
}