import java.util.Scanner;

public class Problema086 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[2][3];
        int[][] t = new int[3][2];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 3; c++) {
                System.out.print("M[" + f + "," + c + "]: ");
                m[f][c] = sc.nextInt();
                t[c][f] = m[f][c];
            }
        }
        System.out.println("Matriz transpuesta:");
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 2; c++) System.out.print(t[f][c] + " ");
            System.out.println();
        }
    }
}
