import java.util.Scanner;
public class Problema_013 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Caracter: ");
        char c = Character.toLowerCase(sc.next().charAt(0));
        String r = (c=='a' || c=='e' || c=='i' || c=='o' || c=='u') ? "ES VOCAL" : "NO ES VOCAL";
        System.out.println("Resultado: " + r);
        sc.close();
    }
}
