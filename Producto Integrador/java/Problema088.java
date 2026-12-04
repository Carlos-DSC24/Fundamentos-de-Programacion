import java.util.Scanner;

public class Problema088 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[2][3];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 3; c++) {
                System.out.print("M[" + f + "," + c + "]: ");
                m[f][c] = sc.nextInt();
            }
        }
        for (int c = 0; c < 3; c++) {
            int scol = 0;
            for (int f = 0; f < 2; f++) scol += m[f][c];
            System.out.println("Suma columna " + c + ": " + scol);
        }
    }
}
