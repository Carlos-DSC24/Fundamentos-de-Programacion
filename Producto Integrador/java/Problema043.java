import java.util.Scanner;

public class Problema043 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero inicial: ");
        int ni = sc.nextInt();
        System.out.print("Numero final: ");
        int nf = sc.nextInt();
        int c = 0, i = ni;
        while (i <= nf) {
            if (i % 5 == 0) c++;
            i++;
        }
        System.out.println("Cantidad: " + c);
    }
}
