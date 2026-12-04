import java.util.Scanner;

public class Problema100 {
    static long potenciaRec(int b, int e) {
        if (e == 0) return 1;
        return b * potenciaRec(b, e - 1);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Base: ");
        int b = sc.nextInt();
        System.out.print("Exponente: ");
        int e = sc.nextInt();
        System.out.println("Potencia: " + potenciaRec(b, e));
    }
}
