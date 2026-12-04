import java.util.Scanner;

public class Problema044 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int c = 0;
        while (n > 0) {
            int d = n % 10;
            if (d % 2 == 0) c++;
            n /= 10;
        }
        System.out.println("Cantidad digitos pares: " + c);
    }
}
