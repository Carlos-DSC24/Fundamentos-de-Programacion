import java.util.Scanner;

public class Problema093 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cadena: ");
        String cad = sc.nextLine();
        String inv = new StringBuilder(cad).reverse().toString();
        System.out.println("Invertida: " + inv);
    }
}
