package Punto1Matriz;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class Punto1Matriz {

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int[][] A = new int[6][6];

        // Lectura de la matriz 6x6 (índices de 0 a 5) usando BufferedReader
        int filasLeidas = 0;
        while (filasLeidas < 6) {
            String linea = br.readLine();
            if (linea == null) break;
            StringTokenizer st = new StringTokenizer(linea);
            int colsLeidas = 0;
            while (st.hasMoreTokens() && colsLeidas < 6) {
                A[filasLeidas][colsLeidas] = Integer.parseInt(st.nextToken());
                colsLeidas++;
            }
            if (colsLeidas == 6) {
                filasLeidas++;
            }
        }

        int sumaPrincipal = 0;
        int sumaSecundaria = 0;
        int mayor = A[0][0];
        int filaMayor = 0;
        int columnaMayor = 0;

        // Suma por filas, mayor elemento y diagonales
        for (int i = 0; i <= 5; i++) {
            int sumaFila = 0;
            for (int j = 0; j <= 5; j++) {
                sumaFila = sumaFila + A[i][j];

                if (A[i][j] > mayor) {
                    mayor = A[i][j];
                    filaMayor = i;
                    columnaMayor = j;
                }

                if (i == j) {
                    sumaPrincipal = sumaPrincipal + A[i][j];
                }

                if ((i + j) == 5) {
                    sumaSecundaria = sumaSecundaria + A[i][j];
                }
            }
            System.out.println("SUMA FILA " + (i + 1) + " = " + sumaFila);
        }

        // Suma por columnas
        for (int j = 0; j <= 5; j++) {
            int sumaColumna = 0;
            for (int i = 0; i <= 5; i++) {
                sumaColumna = sumaColumna + A[i][j];
            }
            System.out.println("SUMA COLUMNA " + (j + 1) + " = " + sumaColumna);
        }

        // Resultados finales
        System.out.println("DIAGONAL PRINCIPAL = " + sumaPrincipal);
        System.out.println("DIAGONAL SECUNDARIA = " + sumaSecundaria);
        System.out.println("MAYOR = " + mayor);
        System.out.println("POSICION (" + filaMayor + "," + columnaMayor + ")");
    }
}