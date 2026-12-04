package REFUGIO;

public class ModuloAdopciones {
    public static void generarContratoAdopcion() {
        if (DatosRefugio.totalAnimales == 0) { System.out.println("No hay mascotas registradas."); return; }
        String busqueda = ValidadorEntradas.leerTextoObligatorio("ID o nombre de la mascota: ");
        int pos = DatosRefugio.buscarPosicionAnimal(busqueda);
        if (pos == -1) { System.out.println("[ERROR] Mascota no encontrada."); return; }
        if (!DatosRefugio.estados[pos].equalsIgnoreCase("Disponible")) {
            System.out.println("[DENEGADO] La mascota no está disponible para adopción."); return;
        }
        String adoptante = ValidadorEntradas.leerTextoObligatorio("Nombre completo del adoptante: ");
        if (!ValidadorEntradas.leerBooleano("¿Cumple entrevista socioambiental? (s/n): ")) {
            System.out.println("[RECHAZADO] No cumple el requisito."); return;
        }
        System.out.println("=== CONTRATO DE ADOPCIÓN ===");
        System.out.println("Adoptante: " + adoptante);
        System.out.println("Mascota: " + DatosRefugio.nombres[pos] + " (" + DatosRefugio.ids[pos] + ")");
        System.out.println("Especie/edad: " + DatosRefugio.obtenerNombreEspecie(DatosRefugio.especies[pos]) + " / " + DatosRefugio.edades[pos] + " años");
        System.out.println("Rescatista: " + DatosRefugio.rescatistas[pos]);
        DatosRefugio.eliminarAnimal(pos);
        System.out.println("[SISTEMA] Adopción registrada; animal retirado del catálogo.");
    }
}
