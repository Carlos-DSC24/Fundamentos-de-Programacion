import java.util.Scanner;

public class Problema054 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int s = 0;
        for (int i = 1; i <= n; i++) s += i * 2;
        System.out.println("Suma: " + s);
    }
}
