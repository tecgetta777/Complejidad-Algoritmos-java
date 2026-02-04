package Algoritmos;

import java.util.*;

public class ComparacionComplejidad {
    public static void main(String[] args) {

        GeneradorMatriz.generar();
        int[] arr = GeneradorMatriz.aplanar();

        int x = arr[new Random().nextInt(arr.length)];

        long inicio, fin;

        inicio = System.nanoTime();
        Busquedas.secuencial(x);
        fin = System.nanoTime();
        System.out.println("Secuencial: " + (fin - inicio));

        Arrays.sort(arr);

        inicio = System.nanoTime();
        Busquedas.binaria(arr, x);
        fin = System.nanoTime();
        System.out.println("Binaria: " + (fin - inicio));

        inicio = System.nanoTime();
        Busquedas.interpolacion(arr, x);
        fin = System.nanoTime();
        System.out.println("Interpolación: " + (fin - inicio));
    }
}
