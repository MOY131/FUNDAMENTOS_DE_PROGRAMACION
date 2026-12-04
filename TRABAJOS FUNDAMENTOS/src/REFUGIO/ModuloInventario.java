package REFUGIO;

public class ModuloInventario {
    public static void controlDeInsumos() {
        System.out.println("--- CONTROL DE INSUMOS ---");
        System.out.printf("Alimento: %.2f kg | Medicamentos: %d unidades%n", DatosRefugio.stockAlimentoKg, DatosRefugio.stockMedicamentos);
        System.out.println("1. Registrar entrada de alimento\n2. Registrar consumo\n3. Volver");
        int opcion = ValidadorEntradas.leerEnteroEnRango("Seleccione (1-3): ", 1, 3);
        if (opcion == 1) {
            double ingreso = ValidadorEntradas.leerDoublePositivo("Kg ingresados: ");
            DatosRefugio.stockAlimentoKg += ingreso;
        } else if (opcion == 2) {
            double consumo = ValidadorEntradas.leerDoublePositivo("Kg consumidos: ");
            if (consumo > DatosRefugio.stockAlimentoKg) System.out.println("[ERROR] Stock insuficiente.");
            else DatosRefugio.stockAlimentoKg -= consumo;
        }
        System.out.printf("Stock actual: %.2f kg%n", DatosRefugio.stockAlimentoKg);
        if (DatosRefugio.stockAlimentoKg < 15.0) System.out.println("[ALERTA] Stock de alimento bajo 15 kg.");
    }
}
