import java.util.Scanner;

public class Problema029 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Mes: ");
        int m = sc.nextInt();
        String l = switch (m) {
            case 1 -> "ENERO"; case 2 -> "FEBRERO"; case 3 -> "MARZO";
            case 4 -> "ABRIL"; case 5 -> "MAYO"; case 6 -> "JUNIO";
            case 7 -> "JULIO"; case 8 -> "AGOSTO"; case 9 -> "SEPTIEMBRE";
            case 10 -> "OCTUBRE"; case 11 -> "NOVIEMBRE"; case 12 -> "DICIEMBRE";
            default -> "NO ES MES VALIDO";
        };
        System.out.println("Mes en letras: " + l);
    }
}
