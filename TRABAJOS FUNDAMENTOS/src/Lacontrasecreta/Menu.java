package Lacontrasecreta;
import java.util.Scanner;

    public class Menu {

        private SistemaSeguridad sistemaSeguridad;
        private GestorIntentos gestorIntentos;
        private Scanner scanner;

        public Menu() {
            this.gestorIntentos = new GestorIntentos();
            this.sistemaSeguridad = new SistemaSeguridad(gestorIntentos);
            this.scanner = new Scanner(System.in);
        }

        public void mostrarMenu() {
            int opcion = 0;

            while (opcion != 3) {
                System.out.println("==========================================");
                System.out.println("     MISIÓN: CONTRASEÑA SECRETA           ");
                System.out.println("==========================================");
                System.out.println("1. Iniciar misión");
                System.out.println("2. Consultar intentos");
                System.out.println("3. Salir del sistema");
                System.out.print("Selecciona una opción: ");

                try {
                    opcion = Integer.parseInt(scanner.next());
                    procesarOpcion(opcion);
                } catch (NumberFormatException e) {
                    System.out.println("\n[!] Error: Ingresa únicamente el número de la opción (1, 2 o 3).\n");
                }
            }
        }

        private void procesarOpcion(int opcion) {
            if (opcion == 1) {
                sistemaSeguridad.iniciarMision(scanner);
            } else if (opcion == 2) {
                gestorIntentos.consultarIntentos();
            } else if (opcion == 3) {
                System.out.println("\nCerrando el sistema de seguridad... ¡Hasta luego!");
            } else {
                System.out.println("\nOpción no válida. Elige una opción entre 1 y 3.\n");
            }
        }

        public static void main(String[] args) {
            Menu programa = new Menu();
            programa.mostrarMenu();
        }
    }
