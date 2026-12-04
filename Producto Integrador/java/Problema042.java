import java.util.Scanner;

public class Problema042 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero inicial: ");
        int ni = sc.nextInt();
        System.out.print("Numero final: ");
        int nf = sc.nextInt();
        int cp = 0, cn = 0, i = ni;
        while (i <= nf) {
            if (i > 0) cp++;
            else if (i < 0) cn++;
            i++;
        }
        System.out.println("Cantidad positivos: " + cp);
        System.out.println("Cantidad negativos: " + cn);
    }
}
