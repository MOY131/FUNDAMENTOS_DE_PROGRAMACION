package REFUGIO;

public class ModuloClinico {
    public static void gestionarExpedienteYAlertas() {
        System.out.println("1. Actualizar ficha clínica\n2. Programar cita médica\n3. Volver");
        int opcion = ValidadorEntradas.leerEnteroEnRango("Seleccione (1-3): ", 1, 3);
        if (opcion == 1) actualizarSanidad();
        else if (opcion == 2) programarCita();
    }

    private static int buscarAnimal() {
        if (DatosRefugio.totalAnimales == 0) { System.out.println("No hay mascotas registradas."); return -1; }
        String texto = ValidadorEntradas.leerTextoObligatorio("Ingrese ID o nombre: ");
        int pos = DatosRefugio.buscarPosicionAnimal(texto);
        if (pos == -1) System.out.println("[ERROR] Animal no encontrado.");
        return pos;
    }

    private static void actualizarSanidad() {
        int pos = buscarAnimal(); if (pos == -1) return;
        System.out.println("Ficha clínica de " + DatosRefugio.nombres[pos]);
        DatosRefugio.vacunas[pos] = ValidadorEntradas.leerBooleano("¿Vacunas completas? (s/n): ");
        DatosRefugio.desparasitados[pos] = ValidadorEntradas.leerBooleano("¿Está desparasitado? (s/n): ");
        DatosRefugio.esterilizados[pos] = ValidadorEntradas.leerBooleano("¿Está esterilizado? (s/n): ");
        if (DatosRefugio.vacunas[pos] && DatosRefugio.desparasitados[pos] && DatosRefugio.esterilizados[pos]) {
            DatosRefugio.estados[pos] = "Disponible";
            System.out.println("[ESTADO] Disponible para adopción.");
        } else {
            DatosRefugio.estados[pos] = "En Tratamiento";
            System.out.println("[ESTADO] En tratamiento.");
        }
    }

    private static void programarCita() {
        int pos = buscarAnimal(); if (pos == -1) return;
        String motivo = ValidadorEntradas.leerTextoObligatorio("Motivo de la cita: ");
        DatosRefugio.requiereCita[pos] = true; DatosRefugio.motivoCita[pos] = motivo;
        System.out.println("[CITA] Programada para " + DatosRefugio.nombres[pos] + ".");
    }

    public static void reporteAlertasSanitarias() {
        int citas = 0, sinVacunas = 0, sinDesparasitacion = 0, sinEsterilizar = 0;
        for (int i = 0; i < DatosRefugio.totalAnimales; i++) {
            if (DatosRefugio.requiereCita[i]) citas++;
            if (!DatosRefugio.vacunas[i]) sinVacunas++;
            if (!DatosRefugio.desparasitados[i]) sinDesparasitacion++;
            if (!DatosRefugio.esterilizados[i]) sinEsterilizar++;
        }
        System.out.println("=== ALERTAS SANITARIAS ===");
        System.out.println("Citas pendientes: " + citas + " | Sin vacunas: " + sinVacunas
                + " | Sin desparasitación: " + sinDesparasitacion + " | Sin esterilizar: " + sinEsterilizar);
        for (int i = 0; i < DatosRefugio.totalAnimales; i++)
            if (DatosRefugio.requiereCita[i]) System.out.println(DatosRefugio.ids[i] + " - " + DatosRefugio.nombres[i] + ": " + DatosRefugio.motivoCita[i]);
    }
}