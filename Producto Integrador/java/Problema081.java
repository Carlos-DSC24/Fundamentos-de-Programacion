import java.util.Scanner;

public class Problema081 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[2][2];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                System.out.print("Elemento [" + f + "," + c + "]: ");
                m[f][c] = sc.nextInt();
            }
        }
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                System.out.print(m[f][c] + " ");
            }
            System.out.println();
        }
    }
}
