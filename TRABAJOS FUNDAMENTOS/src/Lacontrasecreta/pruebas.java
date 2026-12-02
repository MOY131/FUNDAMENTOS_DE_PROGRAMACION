package Lacontrasecreta;
import java.util.Scanner;
public class pruebas {

        public boolean ejecutarPrueba1(Scanner scanner) {
            System.out.println("\n--- PRUEBA 1: Par o Impar ---");
            System.out.println("Determina si el número 28 es 'par' o 'impar'.");

            String respuesta = "";
            boolean entradaValida = false;

            do {
                System.out.print("Tu respuesta (escribe 'par' o 'impar'): ");
                respuesta = scanner.next().trim().toLowerCase();

                if (respuesta.equals("par") || respuesta.equals("impar")) {
                    entradaValida = true;
                } else {
                    System.out.println("[!] Entrada no válida. Escribe únicamente 'par' o 'impar'.");
                }
            } while (!entradaValida);

            if (respuesta.equals("par")) {
                System.out.println("¡Correcto! El 28 es un número par.");
                return true;
            } else {
                System.out.println("Incorrecto. El 28 es par.");
                return false;
            }
        }

        public boolean ejecutarPrueba2(Scanner scanner) {
            System.out.println("\n--- PRUEBA 2: Operación Matemática ---");
            System.out.println("Resuelve la siguiente operación: (15 * 3) - 10");

            int respuestaUsuario = 0;
            boolean entradaValida = false;

            do {
                try {
                    System.out.print("Tu respuesta: ");
                    respuestaUsuario = Integer.parseInt(scanner.next());
                    entradaValida = true;
                } catch (NumberFormatException e) {
                    System.out.println("[!] Error: Debes ingresar un número entero válido.");
                }
            } while (!entradaValida);

            int respuestaCorrecta = (15 * 3) - 10;

            if (respuestaUsuario == respuestaCorrecta) {
                System.out.println("¡Correcto! (15 * 3) - 10 = 35.");
                return true;
            } else {
                System.out.println("Incorrecto. La respuesta correcta era " + respuestaCorrecta + ".");
                return false;
            }
        }

        public boolean ejecutarPrueba3(Scanner scanner) {
            System.out.println("\n--- PRUEBA 3: El Número Secreto ---");
            System.out.println("Adivina el número secreto entre 1 y 10.");

            int numeroSecreto = 7;
            int intentoUsuario = 0;
            boolean entradaValida = false;

            do {
                try {
                    System.out.print("Ingresa tu número (1-10): ");
                    intentoUsuario = Integer.parseInt(scanner.next());

                    if (intentoUsuario >= 1 && intentoUsuario <= 10) {
                        entradaValida = true;
                    } else {
                        System.out.println("[!] Por favor ingresa un número dentro del rango (1 a 10).");
                    }
                } catch (NumberFormatException e) {
                    System.out.println("[!] Error: Debes ingresar un número entero válido.");
                }
            } while (!entradaValida);

            if (intentoUsuario == numeroSecreto) {
                System.out.println("¡Correcto! El número secreto era el 7.");
                return true;
            } else {
                System.out.println("Incorrecto. El número secreto no era ese.");
                return false;
            }
        }
    }
