import java.util.Scanner;

public class Problema062 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Base: ");
        int b = sc.nextInt();
        System.out.print("Exponente: ");
        int e = sc.nextInt();
        long p = 1;
        for (int i = 1; i <= e; i++) p *= b;
        System.out.println("Potencia: " + p);
    }
}
