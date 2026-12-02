package Lacontrasecreta;

import java.util.Scanner;

public class SistemaSeguridad {


        private pruebas pruebas;
        private GestorIntentos gestorIntentos;

        public SistemaSeguridad(GestorIntentos gestorIntentos) {
            this.pruebas = new pruebas();
            this.gestorIntentos = gestorIntentos;
        }

        public void iniciarMision(Scanner scanner) {
            gestorIntentos.reiniciarOportunidades();
            gestorIntentos.registrarIntentoMision();

            System.out.println("\n==========================================");
            System.out.println("       ¡INICIANDO MISIÓN DE ACCESO!       ");
            System.out.println("==========================================");
            System.out.println("Tienes un máximo de 3 oportunidades.");
            System.out.println("Debes superar 3 pruebas consecutivas para desbloquear la computadora.");

            boolean misionCumplida = true;

            for (int pasoPrueba = 1; pasoPrueba <= 3; pasoPrueba++) {

                if (gestorIntentos.getOportunidadesRestantes() <= 0) {
                    misionCumplida = false;
                    break;
                }

                boolean pruebaSuperada = false;

                if (pasoPrueba == 1) {
                    pruebaSuperada = pruebas.ejecutarPrueba1(scanner);
                } else if (pasoPrueba == 2) {
                    pruebaSuperada = pruebas.ejecutarPrueba2(scanner);
                } else if (pasoPrueba == 3) {
                    pruebaSuperada = pruebas.ejecutarPrueba3(scanner);
                }

                if (!pruebaSuperada) {
                    gestorIntentos.perderOportunidad();
                    System.out.println("[!] Respuesta incorrecta. Perdiste 1 oportunidad.");
                    System.out.println("Oportunidades restantes: " + gestorIntentos.getOportunidadesRestantes());

                    if (gestorIntentos.getOportunidadesRestantes() > 0) {
                        System.out.println("Reintentando la prueba actual...");
                        pasoPrueba--;
                    } else {
                        misionCumplida = false;
                        break;
                    }
                }
            }

            if (misionCumplida && gestorIntentos.getOportunidadesRestantes() > 0) {
                System.out.println("\n**************************************************");
                System.out.println(" ¡FELICIDADES! HAS SUPERADO TODAS LAS PRUEBAS.");
                System.out.println(" LA COMPUTADORA HA SIDO DESBLOQUEADA EXITOSAMENTE.");
                System.out.println("**************************************************\n");
                gestorIntentos.registrarMisionExitosa();
            } else {
                System.out.println("\n[X] MISIÓN FALLIDA: Agotaste tus 3 oportunidades.");
                System.out.println("El sistema ha bloqueado el acceso a la computadora.\n");
            }
        }
    }

