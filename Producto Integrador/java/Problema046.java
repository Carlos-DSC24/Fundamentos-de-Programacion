import java.util.Scanner;

public class Problema046 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int ni = 0;
        while (n > 0) {
            int d = n % 10;
            ni = (ni * 10) + d;
            n /= 10;
        }
        System.out.println("Inverso: " + ni);
    }
}
