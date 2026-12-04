import java.util.Scanner;

public class Problema037 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Dado 1: ");
        int d1 = sc.nextInt();
        System.out.print("Dado 2: ");
        int d2 = sc.nextInt();
        System.out.print("Dado 3: ");
        int d3 = sc.nextInt();
        String r;
        if (d1 == 6 && d2 == 6 && d3 == 6) r = "ORO";
        else if ((d1 == 6 && d2 == 6) || (d1 == 6 && d3 == 6) || (d2 == 6 && d3 == 6)) r = "PLATA";
        else if (d1 == 6 || d2 == 6 || d3 == 6) r = "BRONCE";
        else r = "PERDIO";
        System.out.println("Resultado: " + r);
    }
}
