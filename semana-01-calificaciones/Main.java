import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] nombres = new String[5];
        int[][] notas = new int[5][3];
        double[] promedios = new double[5];
        System.out.println("=== SISTEMA DE CALIFICACIONES ===");
        for (int i = 0; i < 5; i++) {
            System.out.println("Ingrese datos del estudiante " + (i + 1) + ":");
            System.out.print("Nombre: ");
            nombres[i] = sc.nextLine();

            for (int j = 0; j < 3; j++) {
                notas[i][j] = leerNota(sc, "Nota " + (j + 1) + ": ");
            }
            promedios[i] = calcularPromedio(notas[i]);
        }
        mostrarResultados(nombres, notas, promedios);
        double promedioGeneral = calcularPromedioGeneral(promedios);
        int notaMaxima = encontrarMaximo(notas);
        int notaMinima = encontrarMinimo(notas);
        int aprobados = contarAprobados(promedios);
        int reprobados = nombres.length - aprobados;
        System.out.println("========== ESTADISTICAS ===========");
        System.out.printf("Promedio general del curso : %.2f\n", promedioGeneral);
        System.out.println("Nota mas alta : " + notaMaxima);
        System.out.println("Nota mas baja : " + notaMinima);
        System.out.printf("Aprobados : %d de %d (%.1f %%)\n", aprobados, nombres.length, aprobados * 100.0 / nombres.length);
        System.out.printf("Reprobados : %d de %d (%.1f %%)\n", reprobados, nombres.length, reprobados * 100.0 / nombres.length);

        sc.close();
    }
    static int leerNota(Scanner sc, String mensaje) {
        int nota = -1;
        while (true) {
            try {
                System.out.print(mensaje);
                nota = Integer.parseInt(sc.nextLine());
                if (nota < 0 || nota > 100) throw new NumberFormatException("La nota debe estar entre 0 y 100");
                break;
            } catch (NumberFormatException e) {
                System.out.println("Error: " + e.getMessage() + ". Intente nuevamente.");
            }
        }
        return nota;
    }

    static double calcularPromedio(int[] notas) {
        int suma = 0;
        for (int n : notas) suma += n;
        return suma / (double) notas.length;
    }

    static String determinarEstado(double promedio) {
        return promedio >= 51 ? "APROBADO" : "REPROBADO";
    }

    static void mostrarResultados(String[] nombres, int[][] notas, double[] promedios) {
        System.out.println("========== RESULTADOS ===========");
        System.out.println("Nombre\tN1\tN2\tN3\tProm\tEstado");
        System.out.println("----------------------------------------------");
        for (int i = 0; i < nombres.length; i++) {
            System.out.printf("%s\t%d\t%d\t%d\t%.1f\t%s\n",
                    nombres[i],
                    notas[i][0],
                    notas[i][1],
                    notas[i][2],
                    promedios[i],
                    determinarEstado(promedios[i]));
        }
    }
    static double calcularPromedioGeneral(double[] promedios) {
        double suma = 0;
        for (double p : promedios) suma += p;
        return suma / promedios.length;
    }
    static int encontrarMaximo(int[][] notas) {
        int max = notas[0][0];
        for (int[] fila : notas) {
            for (int n : fila) {
                if (n > max) max = n;
            }
        }
        return max;
    }
    static int encontrarMinimo(int[][] notas) {
        int min = notas[0][0];
        for (int[] fila : notas) {
            for (int n : fila) {
                if (n < min) min = n;
            }
        }
        return min;
    }
    static int contarAprobados(double[] promedios) {
        int count = 0;
        for (double p : promedios) {
            if (p >= 51) count++;
        }
        return count;
    }
}