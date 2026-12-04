import java.util.Scanner;

public class Problema032 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dia: ");
        int d = sc.nextInt();
        System.out.print("Mes: ");
        int m = sc.nextInt();
        String e = "";
        switch (m) {
            case 1, 2, 3 -> { e = "VERANO"; if (m == 3 && d > 20) e = "OTONO"; }
            case 4, 5, 6 -> { e = "OTONO"; if (m == 6 && d > 21) e = "INVIERNO"; }
            case 7, 8, 9 -> { e = "INVIERNO"; if (m == 9 && d > 22) e = "PRIMAVERA"; }
            case 10, 11, 12 -> { e = "PRIMAVERA"; if (m == 12 && d > 20) e = "VERANO"; }
        }
        System.out.println("Estacion: " + e);
    }
}
