import java.util.Scanner;
public class Problema_014 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        String r = (n % 3 == 0 && n % 5 == 0) ? "ES MULTIPLO DE 3 Y 5" : "NO ES MULTIPLO DE 3 Y 5";
        System.out.println("Resultado: " + r);
        sc.close();
    }
}
