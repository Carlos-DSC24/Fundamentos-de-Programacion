import java.util.Scanner;

public class Problema084 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[][] m = new int[3][3];
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                System.out.print("Elemento [" + f + "," + c + "]: ");
                m[f][c] = sc.nextInt();
            }
        }
        int s = 0;
        for (int f = 0; f < 3; f++) s += m[f][f];
        System.out.println("Suma diagonal principal: " + s);
    }
}
