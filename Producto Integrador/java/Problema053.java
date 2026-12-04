import java.util.Scanner;

public class Problema053 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero inicial: ");
        int ni = sc.nextInt();
        System.out.print("Numero final: ");
        int nf = sc.nextInt();
        int c = 0;
        for (int i = ni; i <= nf; i++) {
            if (i % 5 == 0) c++;
        }
        System.out.println("Cantidad: " + c);
    }
}
