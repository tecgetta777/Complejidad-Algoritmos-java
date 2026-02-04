package Algoritmos;


public class Busquedas {

    public static boolean secuencial(int x) {
        for (int[] fila : GeneradorMatriz.matriz)
            for (int v : fila)
                if (v == x || v == -x) return true;
        return false;
    }

    public static boolean binaria(int[] arr, int x) {
        int ini = 0, fin = arr.length - 1;
        while (ini <= fin) {
            int mid = (ini + fin) / 2;
            if (arr[mid] == x) return true;
            if (arr[mid] < x) ini = mid + 1;
            else fin = mid - 1;
        }
        return false;
    }

    public static boolean interpolacion(int[] arr, int x) {
        int low = 0, high = arr.length - 1;
        while (low <= high && x >= arr[low] && x <= arr[high]) {
            int pos = low + ((x - arr[low]) * (high - low)) / (arr[high] - arr[low]);
            if (arr[pos] == x) return true;
            if (arr[pos] < x) low = pos + 1;
            else high = pos - 1;
        }
        return false;
    }
}
