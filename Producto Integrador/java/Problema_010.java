import java.util.Scanner;
public class Problema_010 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Tiempo en segundos: ");
        int t = sc.nextInt();
        int h = t / 3600;
        t %= 3600;
        int m = t / 60;
        int s = t % 60;
        System.out.println("Horas: " + h);
        System.out.println("Minutos: " + m);
        System.out.println("Segundos: " + s);
        sc.close();
    }
}
