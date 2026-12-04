import java.util.Scanner;

public class Problema056 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        int c = 0;
        while (n1 >= n2) {
            n1 -= n2;
            c++;
        }
        System.out.println("Cociente: " + c);
        System.out.println("Residuo: " + n1);
    }
}
