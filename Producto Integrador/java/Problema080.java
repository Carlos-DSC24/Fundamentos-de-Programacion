import java.util.Scanner;

public class Problema080 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        int c = 0;
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            a[i] = sc.nextInt();
            if (a[i] > 0) c++;
        }
        double p = (c * 100.0) / 5.0;
        System.out.println("Porcentaje positivos: " + p + "%");
    }
}
