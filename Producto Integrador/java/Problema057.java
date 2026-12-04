import java.util.Scanner;

public class Problema057 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero: ");
        int n = sc.nextInt();
        int c = 0;
        do {
            n /= 10;
            c++;
        } while (n != 0);
        System.out.println("Cantidad de cifras: " + c);
    }
}
