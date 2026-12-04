import java.util.Scanner;

public class Problema035 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Mes: ");
        int m = sc.nextInt();
        System.out.print("Ano: ");
        int a = sc.nextInt();
        int d = 0; String ml = "";
        switch (m) {
            case 1 -> { d = 31; ml = "Enero"; }
            case 2 -> { d = ((a % 4 == 0) && (a % 100 != 0 || a % 400 == 0)) ? 29 : 28; ml = "Febrero"; }
            case 3 -> { d = 31; ml = "Marzo"; }
            case 4 -> { d = 30; ml = "Abril"; }
            case 5 -> { d = 31; ml = "Mayo"; }
            case 6 -> { d = 30; ml = "Junio"; }
            case 7 -> { d = 31; ml = "Julio"; }
            case 8 -> { d = 31; ml = "Agosto"; }
            case 9 -> { d = 30; ml = "Septiembre"; }
            case 10 -> { d = 31; ml = "Octubre"; }
            case 11 -> { d = 30; ml = "Noviembre"; }
            case 12 -> { d = 31; ml = "Diciembre"; }
        }
        System.out.println("Mes: " + ml);
        System.out.println("Dias: " + d);
    }
}
