import java.util.Scanner;

public class Problema023 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("a: ");
        double a = sc.nextDouble();
        System.out.print("b: ");
        double b = sc.nextDouble();
        double x = (a != 0) ? -b / a : 0;
        System.out.println("x: " + x);
    }
}
