import java.util.Scanner;
import java.util.Arrays;
public class Problema_018 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] v = new int[3];
        for (int i = 0; i < 3; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            v[i] = sc.nextInt();
        }
        Arrays.sort(v);
        System.out.println("Orden ascendente: " + v[0] + ", " + v[1] + ", " + v[2]);
        sc.close();
    }
}
