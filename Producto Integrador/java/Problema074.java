import java.util.Scanner;

public class Problema074 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        int m = a[0];
        for (int i = 1; i < 5; i++) if (a[i] < m) m = a[i];
        System.out.println("Menor: " + m);
    }
}
