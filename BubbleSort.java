import java.util.Arrays;
import java.util.Random;

/**
 * Burbuja mejorado (con "marca" del último intercambio).
 * - Optimiza reduciendo el rango a revisar con el índice del último swap.
 *
 * Ejecución:
 *   javac BubbleSortMejorado.java
 *   java BubbleSortMejorado
 *
 * Salida:
 *   CSV por consola con: size,scenario,avg_ms
 */
public class BubbleSortMejorado {

    // Algoritmo Burbuja mejorado: usa la posición del último intercambio.
    public static void bubbleSortMejorado(int[] a) {
        int n = a.length;
        int limite = n - 1;

        while (limite > 0) {
            int ultimoIntercambio = 0; // "marca"
            for (int i = 0; i < limite; i++) {
                if (a[i] > a[i + 1]) {
                    int tmp = a[i];
                    a[i] = a[i + 1];
                    a[i + 1] = tmp;
                    ultimoIntercambio = i; // aquí fue el último swap
                }
            }
            // Desde ultimoIntercambio+1 hasta limite ya quedó ordenado
            limite = ultimoIntercambio;
        }
    }

    // Generadores de arreglos
    public static int[] generarAleatorio(int n, long seed) {
        Random r = new Random(seed);
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = r.nextInt(n * 10 + 1);
        return a;
    }

    public static int[] generarCreciente(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = i;
        return a;
    }

    public static int[] generarDecreciente(int n) {
        int[] a = new int[n];
        for (int i = 0; i < n; i++) a[i] = (n - 1) - i;
        return a;
    }

    // Benchmark simple: promedia varias corridas, copiando el arreglo base cada vez.
    public static double medirPromedioMs(int[] base, int repeticiones) {
        long totalNs = 0;
        for (int k = 0; k < repeticiones; k++) {
            int[] copia = Arrays.copyOf(base, base.length);
            long t0 = System.nanoTime();
            bubbleSortMejorado(copia);
            long t1 = System.nanoTime();
            totalNs += (t1 - t0);
        }
        return (totalNs / 1_000_000.0) / repeticiones; // ms
    }

    public static void main(String[] args) {
        // Tamaños para pruebas (puedes ajustarlos si tu PC es muy lenta/rápida)
        int[] sizes = new int[] {200, 400, 800, 1200, 1600, 2000, 2400, 2800, 3200};

        // Repeticiones por tamaño
        int reps = 8;

        System.out.println("size,scenario,avg_ms");

        long seedBase = 12345L;
        for (int n : sizes) {
            // Aleatorio
            int[] aRand = generarAleatorio(n, seedBase + n);
            double msRand = medirPromedioMs(aRand, reps);
            System.out.printf("%d,aleatorio,%.6f%n", n, msRand);

            // Creciente
            int[] aAsc = generarCreciente(n);
            double msAsc = medirPromedioMs(aAsc, reps);
            System.out.printf("%d,creciente,%.6f%n", n, msAsc);

            // Decreciente
            int[] aDesc = generarDecreciente(n);
            double msDesc = medirPromedioMs(aDesc, reps);
            System.out.printf("%d,decreciente,%.6f%n", n, msDesc);
        }
    }
}
