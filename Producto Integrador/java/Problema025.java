import java.util.Scanner;

public class Problema025 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Hora: ");
        int h = sc.nextInt();
        System.out.print("Minuto: ");
        int m = sc.nextInt();
        System.out.print("Segundo: ");
        int s = sc.nextInt();
        s++;
        if (s == 60) {
            s = 0; m++;
            if (m == 60) {
                m = 0; h++;
                if (h == 24) h = 0;
            }
        }
        System.out.println("Hora: " + h);
        System.out.println("Minuto: " + m);
        System.out.println("Segundo: " + s);
    }
}
