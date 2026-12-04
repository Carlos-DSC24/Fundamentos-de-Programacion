import java.util.Scanner;

public class Problema055 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        long f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        System.out.println("Factorial: " + f);
    }
}
