import java.util.Scanner;

public class Problema028 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Canal: ");
        int c = sc.nextInt();
        String n = switch (c) {
            case 2 -> "FRECUENCIA LATINA";
            case 4 -> "AMERICA TELEVISION";
            case 5 -> "PANAMERICANA TELEVISION";
            case 7 -> "TV PERU";
            case 9 -> "ANDINA DE TELEVISION";
            case 11 -> "RED GLOBAL";
            case 13 -> "URANIO 15";
            default -> "NO ES UN CANAL VALIDO";
        };
        System.out.println("Nombre: " + n);
    }
}
