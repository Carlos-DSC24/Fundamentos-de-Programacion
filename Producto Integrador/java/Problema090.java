import java.util.Scanner;

public class Problema090 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                System.out.print("M[" + f + "," + c + "]: ");
                m[f][c] = sc.nextInt();
            }
        }
        boolean sim = true;
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                if (m[f][c] != m[c][f]) sim = false;
            }
        }
        System.out.println(sim ? "ES SIMETRICA" : "NO ES SIMETRICA");
    }
}
