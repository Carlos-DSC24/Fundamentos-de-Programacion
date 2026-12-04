import java.util.Scanner;

public class Problema085 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] s = new int[2][2];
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
                s[f][c] = a[f][c] + b[f][c];
            }
        }
        System.out.println("Matriz suma:");
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) System.out.print(s[f][c] + " ");
            System.out.println();
        }
    }
}
