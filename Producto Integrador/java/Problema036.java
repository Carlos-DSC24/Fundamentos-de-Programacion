import java.util.Scanner;

public class Problema036 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Empresa (1/2/3): ");
        int e = sc.nextInt();
        System.out.print("Producto (101/102/103): ");
        int p = sc.nextInt();
        String c = switch (e) {
            case 1 -> switch (p) { case 101 -> "EXCELENTE"; case 102 -> "BUENA"; case 103 -> "REGULAR"; default -> ""; };
            case 2 -> switch (p) { case 101 -> "BUENA"; case 102 -> "REGULAR"; case 103 -> "MALA"; default -> ""; };
            case 3 -> switch (p) { case 101 -> "REGULAR"; case 102 -> "MALA"; case 103 -> "PESIMA"; default -> ""; };
            default -> "";
        };
        System.out.println("Calidad: " + c);
    }
}
