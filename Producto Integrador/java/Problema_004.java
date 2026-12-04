import java.util.Scanner;
public class Problema_004 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Base (a): ");
        int a = sc.nextInt();
        System.out.print("Exponente (n): ");
        int n = sc.nextInt();
        long p = (long) Math.pow(a, n);
        System.out.println("Potencia: " + p);
        sc.close();
    }
}
