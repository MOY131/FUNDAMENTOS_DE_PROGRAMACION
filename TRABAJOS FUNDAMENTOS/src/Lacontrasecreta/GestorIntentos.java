package Lacontrasecreta;

public class GestorIntentos {

        private int oportunidadesRestantes;
        private int misionesIniciadas;
        private int misionesExitosas;

        public GestorIntentos() {
            this.oportunidadesRestantes = 3;
            this.misionesIniciadas = 0;
            this.misionesExitosas = 0;
        }

        public int getOportunidadesRestantes() {
            return oportunidadesRestantes;
        }

        public void perderOportunidad() {
            if (oportunidadesRestantes > 0) {
                oportunidadesRestantes--;
            }
        }

        public void reiniciarOportunidades() {
            this.oportunidadesRestantes = 3;
        }

        public void registrarIntentoMision() {
            misionesIniciadas++;
        }

        public void registrarMisionExitosa() {
            misionesExitosas++;
        }

        public void consultarIntentos() {
            System.out.println("\n==========================================");
            System.out.println("       ESTADO Y CONSULTA DE INTENTOS      ");
            System.out.println("==========================================");
            System.out.println("Oportunidades restantes actual: " + oportunidadesRestantes + " / 3");
            System.out.println("Total de misiones iniciadas: " + misionesIniciadas);
            System.out.println("Misiones completadas con éxito: " + misionesExitosas);
            System.out.println("==========================================\n");
        }
    }
