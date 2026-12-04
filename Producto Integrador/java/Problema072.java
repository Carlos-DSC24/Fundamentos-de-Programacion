import java.util.Scanner;

public class Problema072 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int s = 0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            a[i] = sc.nextInt();
            s += a[i];
        }
        System.out.println("Suma: " + s);
    }
}
