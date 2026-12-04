import java.util.Scanner;

public class Problema099 {
    static int fibonacciRec(int n) {
        if (n <= 1) return n;
        return fibonacciRec(n - 1) + fibonacciRec(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Posicion: ");
        int n = sc.nextInt();
        System.out.println("Fibonacci: " + fibonacciRec(n));
    }
}
