import java.util.Scanner;

public class Problema089 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] p = new int[2][2];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                System.out.print("A[" + f + "," + c + "]: ");
                a[f][c] = sc.nextInt();
            }
        }
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                System.out.print("B[" + f + "," + c + "]: ");
                b[f][c] = sc.nextInt();
            }
        }
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                for (int k = 0; k < 2; k++) p[f][c] += a[f][k] * b[k][c];
            }
        }
        System.out.println("Matriz producto:");
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) System.out.print(p[f][c] + " ");
            System.out.println();
        }
    }
}
