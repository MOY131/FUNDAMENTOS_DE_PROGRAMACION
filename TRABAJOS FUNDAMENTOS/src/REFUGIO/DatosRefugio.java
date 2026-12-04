package REFUGIO;

public class DatosRefugio {
    public static final int MAX_ANIMALES = 50;
    public static String[] ids = new String[MAX_ANIMALES];
    public static String[] nombres = new String[MAX_ANIMALES];
    public static int[] especies = new int[MAX_ANIMALES];
    public static int[] edades = new int[MAX_ANIMALES];
    public static String[] rescatistas = new String[MAX_ANIMALES];
    public static String[] estados = new String[MAX_ANIMALES];
    public static boolean[] vacunas = new boolean[MAX_ANIMALES];
    public static boolean[] desparasitados = new boolean[MAX_ANIMALES];
    public static boolean[] esterilizados = new boolean[MAX_ANIMALES];
    public static boolean[] requiereCita = new boolean[MAX_ANIMALES];
    public static String[] motivoCita = new String[MAX_ANIMALES];
    public static int totalAnimales = 0;
    public static int siguienteId = 1;
    public static double stockAlimentoKg = 45.0;
    public static int stockMedicamentos = 15;

    public static int buscarPosicionAnimal(String criterio) {
        String clave = criterio.trim();
        for (int i = 0; i < totalAnimales; i++) {
            if (ids[i].equalsIgnoreCase(clave) || nombres[i].equalsIgnoreCase(clave)) return i;
        }
        return -1;
    }

    public static String obtenerNombreEspecie(int codigo) {
        switch (codigo) {
            case 1: return "Perro";
            case 2: return "Gato";
            default: return "Otro";
        }
    }

    public static void eliminarAnimal(int pos) {
        if (pos < 0 || pos >= totalAnimales) {
            System.out.println("[ERROR] Posición inválida.");
            return;
        }
        for (int i = pos; i < totalAnimales - 1; i++) {
            ids[i] = ids[i + 1]; nombres[i] = nombres[i + 1];
            especies[i] = especies[i + 1]; edades[i] = edades[i + 1];
            rescatistas[i] = rescatistas[i + 1]; estados[i] = estados[i + 1];
            vacunas[i] = vacunas[i + 1]; desparasitados[i] = desparasitados[i + 1];
            esterilizados[i] = esterilizados[i + 1]; requiereCita[i] = requiereCita[i + 1];
            motivoCita[i] = motivoCita[i + 1];
        }
        totalAnimales--;
        ids[totalAnimales] = null; nombres[totalAnimales] = null;
        rescatistas[totalAnimales] = null; estados[totalAnimales] = null;
        motivoCita[totalAnimales] = null;
        System.out.println("[SISTEMA] Registro eliminado correctamente.");
    }
}