import java.util.Scanner;

public class Problema092 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Cadena: ");
        String cad = sc.nextLine().toLowerCase();
        int v = 0;
        for (int i = 0; i < cad.length(); i++) {
            char c = cad.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') v++;
        }
        System.out.println("Vocales: " + v);
    }
}
