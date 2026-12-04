import java.util.Scanner;
public class Problema_007 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese N: ");
        int n = sc.nextInt();
        int s = (n * (n + 1)) / 2;
        System.out.println("Suma: " + s);
        sc.close();
    }
}
