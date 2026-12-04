import java.util.Scanner;

public class Problema038 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dia: ");
        int d = sc.nextInt();
        System.out.print("Mes: ");
        int m = sc.nextInt();
        System.out.print("Ano: ");
        int a = sc.nextInt();
        String ml = switch (m) {
            case 1 -> "Enero"; case 2 -> "Febrero"; case 3 -> "Marzo";
            case 4 -> "Abril"; case 5 -> "Mayo"; case 6 -> "Junio";
            case 7 -> "Julio"; case 8 -> "Agosto"; case 9 -> "Septiembre";
            case 10 -> "Octubre"; case 11 -> "Noviembre"; case 12 -> "Diciembre";
            default -> "";
        };
        System.out.println(d + " de " + ml + " de " + a);
    }
}
