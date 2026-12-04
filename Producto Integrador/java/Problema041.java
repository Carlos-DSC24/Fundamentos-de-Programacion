import java.util.Scanner;

public class Problema041 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int s = 0, i = 1;
        while (i <= n) {
            s += i;
            i++;
        }
        System.out.println("Suma: " + s);
    }
}
