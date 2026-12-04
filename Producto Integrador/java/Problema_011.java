import java.util.Scanner;
public class Problema_011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        int m = (n1 > n2) ? n1 : n2;
        System.out.println("Mayor: " + m);
        sc.close();
    }
}
