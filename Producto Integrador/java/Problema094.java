import java.util.Scanner;

public class Problema094 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Palabra: ");
        String cad = sc.nextLine().toLowerCase();
        String inv = new StringBuilder(cad).reverse().toString();
        System.out.println(cad.equals(inv) ? "ES PALINDROMO" : "NO ES PALINDROMO");
    }
}
