import java.util.Scanner;
public class Problema_017 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int r = (n % 2 != 0) ? n * 2 : n * 3;
        System.out.println("Resultado: " + r);
        sc.close();
    }
}
