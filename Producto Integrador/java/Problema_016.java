import java.util.Scanner;
public class Problema_016 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero 1: "); int n1 = sc.nextInt();
        System.out.print("Numero 2: "); int n2 = sc.nextInt();
        System.out.print("Numero 3: "); int n3 = sc.nextInt();
        int m = Math.max(n1, Math.max(n2, n3));
        System.out.println("Mayor: " + m);
        sc.close();
    }
}
