import java.util.Scanner;

public class Problema075 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int cp = 0, ci = 0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            a[i] = sc.nextInt();
            if (a[i] % 2 == 0) cp++;
            else ci++;
        }
        System.out.println("Pares: " + cp);
        System.out.println("Impares: " + ci);
    }
}
