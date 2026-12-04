import java.util.Scanner;

public class Problema076 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            System.out.print("Numero " + (i + 1) + ": ");
            a[i] = sc.nextInt();
        }
        System.out.print("Numero a buscar: ");
        int b = sc.nextInt();
        int pos = -1;
        for (int i = 0; i < 5; i++) {
            if (a[i] == b) {
                pos = i;
                break;
            }
        }
        if (pos != -1) System.out.println("Encontrado en posicion: " + pos);
        else System.out.println("No encontrado");
    }
}
