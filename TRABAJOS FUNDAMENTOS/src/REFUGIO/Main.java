package REFUGIO;

public class Main {
    public static void main(String[] args) {
        int opcion;
        do {
            mostrarMenu();
            opcion = ValidadorEntradas.leerEnteroEnRango("Seleccione una opción (1-8): ", 1, 8);
            System.out.println();
            switch (opcion) {
                case 1: ModuloRescates.registrarNuevoRescate(); break;
                case 2: ModuloClinico.gestionarExpedienteYAlertas(); break;
                case 3: ModuloClinico.reporteAlertasSanitarias(); break;
                case 4: ModuloInventario.controlDeInsumos(); break;
                case 5: ModuloAdopciones.generarContratoAdopcion(); break;
                case 6: ModuloRescates.darDeBajaMascota(); break;
                case 7: ModuloRescates.mostrarCatalogoGeneral(); break;
                case 8: System.out.println("Gracias por usar el sistema."); break;
            }
            if (opcion != 8) ValidadorEntradas.pausar();
        } while (opcion != 8);
    }

    public static void mostrarMenu() {
        System.out.println("\n=== SISTEMA DE GESTIÓN DE REFUGIO DE ANIMALES ===");
        System.out.println("1. Registrar rescate\n2. Ficha clínica y citas\n3. Alertas sanitarias\n4. Inventario");
        System.out.println("5. Adopción y contrato\n6. Baja manual\n7. Catálogo general\n8. Salir");
    }
}
