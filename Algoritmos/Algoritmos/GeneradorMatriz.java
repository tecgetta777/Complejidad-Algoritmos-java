package Algoritmos;


import java.util.Random;

public class GeneradorMatriz {
    public static int N = 1000;
    public static int[][] matriz = new int[N][N];

    public static void generar() {
        Random r = new Random();
        for (int i = 0; i < N; i++) {
            for (int j = 0; j < N; j++) {
                matriz[i][j] = r.nextInt(20001) - 10000;
            }
        }
    }

    public static int[] aplanar() {
        int[] arr = new int[N * N];
        int k = 0;
        for (int[] fila : matriz)
            for (int x : fila)
                arr[k++] = x;
        return arr;
    }
}
