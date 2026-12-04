import java.util.Scanner;

public class Problema096 {
    static int sumar(int a, int b) {
        return a + b;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        System.out.println("Suma: " + sumar(n1, n2));
    }
}
