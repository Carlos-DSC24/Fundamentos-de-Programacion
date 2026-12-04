import java.util.Scanner;

public class Problema098 {
    static long factorialRec(int n) {
        if (n <= 1) return 1;
        return n * factorialRec(n - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        System.out.println("Factorial: " + factorialRec(n));
    }
}
