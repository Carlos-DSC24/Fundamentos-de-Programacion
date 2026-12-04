import java.util.Scanner;

public class Problema078 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        System.out.println("Arreglo invertido:");
        for (int i = 4; i >= 0; i--) System.out.println(a[i]);
    }
}
