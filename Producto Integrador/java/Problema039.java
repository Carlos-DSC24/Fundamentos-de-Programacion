import java.util.Scanner;

public class Problema039 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dia: ");
        int d = sc.nextInt();
        System.out.print("Mes: ");
        int m = sc.nextInt();
        System.out.print("Ano: ");
        int a = sc.nextInt();
        int dmax = switch (m) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> ((a % 4 == 0) && (a % 100 != 0 || a % 400 == 0)) ? 29 : 28;
            default -> 30;
        };
        d++;
        if (d > dmax) {
            d = 1; m++;
            if (m == 13) { m = 1; a++; }
        }
        System.out.println("Dia: " + d);
        System.out.println("Mes: " + m);
        System.out.println("Ano: " + a);
    }
}
