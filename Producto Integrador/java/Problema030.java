import java.util.Scanner;

public class Problema030 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Mes: ");
        int m = sc.nextInt();
        String e = switch (m) {
            case 1, 2, 3 -> "VERANO";
            case 4, 5, 6 -> "OTONO";
            case 7, 8, 9 -> "INVIERNO";
            case 10, 11, 12 -> "PRIMAVERA";
            default -> "";
        };
        System.out.println("Estacion: " + e);
    }
}
