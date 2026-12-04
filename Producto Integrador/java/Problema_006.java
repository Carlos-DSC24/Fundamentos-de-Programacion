import java.util.Scanner;
public class Problema_006 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Numero de 5 digitos: ");
        int n = sc.nextInt();
        int ni = 0;
        for (int i = 0; i < 4; i++) {
            ni = ni * 10 + (n % 10);
            n /= 10;
        }
        ni = ni * 10 + n;
        System.out.println("Inverso: " + ni);
        sc.close();
    }
}
