
package complejohabitacional;
 
 import java.util.Scanner;
import java.util.Random;

public class ComplejoHabitacional {

    
     static final int TORRES = 7;
    static final int PISOS = 20;
    static final int APTOS = 6;
    
    public static void main(String[] args) {
       
  {

        int[][][] complejo = new int[TORRES][PISOS][APTOS];
        Random rand = new Random();

        // Llenar con datos aleatorios: 0 = disponible, 1-5 = habitantes
        for (int t = 0; t < TORRES; t++)
            for (int p = 0; p < PISOS; p++)
                for (int a = 0; a < APTOS; a++)
                    complejo[t][p][a] = rand.nextInt(6); // 0 a 5

        // ── Reporte 1: Promedio de habitantes por piso ──────────────────────────
        System.out.println("=== Promedio de habitantes por piso ===");
        for (int p = 0; p < PISOS; p++) {
            int total = 0;
            for (int t = 0; t < TORRES; t++)
                for (int a = 0; a < APTOS; a++)
                    total += complejo[t][p][a];
            System.out.printf("Piso %2d: %.2f hab/torre%n", p + 1, (double) total / TORRES);
        }

        // ── Reporte 2: Total de habitantes del complejo ─────────────────────────
        int totalComplejo = 0;
        for (int t = 0; t < TORRES; t++)
            for (int p = 0; p < PISOS; p++)
                for (int a = 0; a < APTOS; a++)
                    totalComplejo += complejo[t][p][a];
        System.out.println("\n=== Total de habitantes del complejo ===");
        System.out.println("Total: " + totalComplejo + " habitantes");

        // ── Reporte 3: Promedio de habitantes por torre ─────────────────────────
        System.out.println("\n=== Promedio de habitantes por torre ===");
        for (int t = 0; t < TORRES; t++) {
            int total = 0;
            for (int p = 0; p < PISOS; p++)
                for (int a = 0; a < APTOS; a++)
                    total += complejo[t][p][a];
            System.out.printf("Torre %d: %.2f hab/piso%n", t + 1, (double) total / PISOS);
        }

        // ── Reporte 4: Aptos disponibles para alquiler ──────────────────────────
        System.out.println("\n=== Apartamentos disponibles para alquiler ===");
        int disponibles = 0;
        for (int t = 0; t < TORRES; t++)
            for (int p = 0; p < PISOS; p++)
                for (int a = 0; a < APTOS; a++)
                    if (complejo[t][p][a] == 0) {
                        System.out.printf("Torre %d | Piso %2d | Apto %d%n", t + 1, p + 1, a + 1);
                        disponibles++;
                    }
        System.out.println("Total disponibles: " + disponibles);
    }
}