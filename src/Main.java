import java.util.Scanner;

public class Main {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BubbleSort bs = new BubbleSort();

        System.out.print("Cantidad de números: ");
        int n = sc.nextInt();
        int[] arreglo = new int[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Número " + (i + 1) + ": ");
            arreglo[i] = sc.nextInt();
        }

        int[] original = arreglo.clone();
        bs.ordenar(arreglo);

        int minimo = arreglo[0];
        int maximo = arreglo[n - 1];
        int diferencia = maximo - minimo;

        System.out.print("Arreglo original: ");
        mostrar(original);
        System.out.print("Arreglo ordenado: ");
        mostrar(arreglo);

        System.out.println("Mínimo: " + minimo);
        System.out.println("Máximo: " + maximo);
        System.out.println("Diferencia: " + diferencia);
    }
    public static void mostrar(int[] arr) {
        System.out.print("[");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) System.out.print(", ");
        }
    }
}
