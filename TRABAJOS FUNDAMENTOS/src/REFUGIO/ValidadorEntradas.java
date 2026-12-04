package REFUGIO;

import java.util.Scanner;

public class ValidadorEntradas {
    public static Scanner scanner = new Scanner(System.in);

    public static int leerEnteroValido(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Ingrese un número entero válido.");
            }
        }
    }

    public static int leerEnteroEnRango(String mensaje, int min, int max) {
        int valor;
        do {
            valor = leerEnteroValido(mensaje);
            if (valor < min || valor > max)
                System.out.println("[ERROR] Ingrese un valor entre " + min + " y " + max + ".");
        } while (valor < min || valor > max);
        return valor;
    }

    public static double leerDoublePositivo(String mensaje) {
        while (true) {
            try {
                System.out.print(mensaje);
                double valor = Double.parseDouble(scanner.nextLine().trim());
                if (Double.isFinite(valor) && valor >= 0) return valor;
                System.out.println("[ERROR] Ingrese un valor finito mayor o igual a cero.");
            } catch (NumberFormatException e) {
                System.out.println("[ERROR] Ingrese un número decimal válido.");
            }
        }
    }

    public static String leerTextoObligatorio(String mensaje) {
        String texto;
        do {
            System.out.print(mensaje);
            texto = scanner.nextLine().trim();
            if (texto.isEmpty()) System.out.println("[ERROR] El campo no puede quedar vacío.");
        } while (texto.isEmpty());
        return texto;
    }

    public static boolean leerBooleano(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String resp = scanner.nextLine().trim().toLowerCase();
            if (resp.equals("s") || resp.equals("si") || resp.equals("sí") || resp.equals("1")) return true;
            if (resp.equals("n") || resp.equals("no") || resp.equals("2")) return false;
            System.out.println("[ERROR] Responda con s o n.");
        }
    }

    public static void pausar() {
        System.out.println("\nPresione ENTER para continuar...");
        scanner.nextLine();
    }
}