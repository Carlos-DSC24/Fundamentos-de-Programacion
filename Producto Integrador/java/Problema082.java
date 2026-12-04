import java.util.Scanner;

public class Problema082 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[2][2];
        int s = 0;
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                System.out.print("Elemento [" + f + "," + c + "]: ");
                m[f][c] = sc.nextInt();
                s += m[f][c];
            }
        }
        System.out.println("Suma matriz: " + s);
    }
}
