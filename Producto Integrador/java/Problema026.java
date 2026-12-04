import java.util.Scanner;

public class Problema026 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        String d = switch (n) {
            case 1 -> "DOMINGO";
            case 2 -> "LUNES";
            case 3 -> "MARTES";
            case 4 -> "MIERCOLES";
            case 5 -> "JUEVES";
            case 6 -> "VIERNES";
            case 7 -> "SABADO";
            default -> "";
        };
        System.out.println("Dia: " + d);
    }
}
