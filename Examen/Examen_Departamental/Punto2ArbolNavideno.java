package Punto2ArbolNavideno;

public class Punto2ArbolNavideno {
    public static void main(String[] args) {
        char[][] matriz = new char[10][10];

        // 1. Inicializar toda la matriz con espacios en blanco
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                matriz[i][j] = ' ';
            }
        }

        // 2. Construir copa y tronco en la matriz usando ciclos anidados
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                // Copa del árbol (filas 0 a 6)
                if (i == 0 && j == 4) {
                    matriz[i][j] = '*';
                } else if (i == 1 && j >= 3 && j <= 5) {
                    matriz[i][j] = '*';
                } else if (i == 2 && j >= 2 && j <= 6) {
                    matriz[i][j] = '*';
                } else if (i == 3 && j >= 1 && j <= 7) {
                    matriz[i][j] = '*';
                } else if (i == 4 && j >= 0 && j <= 8) {
                    matriz[i][j] = '*';
                } else if (i == 5 && j >= 2 && j <= 6) {
                    matriz[i][j] = '*';
                } else if (i == 6 && j >= 1 && j <= 7) {
                    matriz[i][j] = '*';
                }

                // Tronco del árbol (filas 7 a 9)
                if (i >= 7 && i <= 9 && (j == 3 || j == 4)) {
                    matriz[i][j] = '*';
                }
            }
        }

        // 3. Imprimir el contenido completo de la matriz
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 10; j++) {
                System.out.print(matriz[i][j]);
            }
            System.out.println();
        }
    }
}