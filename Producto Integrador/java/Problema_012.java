import java.util.Scanner;
public class Problema_012 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        String r = (n > 0) ? "POSITIVO" : (n < 0) ? "NEGATIVO" : "NEUTRO";
        System.out.println("Resultado: " + r);
        sc.close();
    }
}
