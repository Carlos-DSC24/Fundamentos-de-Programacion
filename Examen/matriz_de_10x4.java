package ExamenParcial2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class matriz_de_10x4 {

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        // Matriz bidimensional de 10x4: [Código, Nombre, Precio, Cantidad]
        String[][] productos = new String[10][4];

        for (int i = 0; i < 10; i++) {
            System.out.println("--- Producto " + (i + 1) + " ---");
            System.out.print("Codigo: ");
            productos[i][0] = br.readLine();

            System.out.print("Nombre: ");
            productos[i][1] = br.readLine();

            System.out.print("Precio: ");
            productos[i][2] = br.readLine();

            System.out.print("Cantidad: ");
            productos[i][3] = br.readLine();
        }

        int stockTotal = 0;
        int productosAgotados = 0;
        int mayorStock = convertirAEntero(productos[0][3]);
        String codigoMayor = productos[0][0];

        for (int i = 0; i < 10; i++) {
            int cantidad = convertirAEntero(productos[i][3]);
            stockTotal = stockTotal + cantidad;

            if (cantidad == 0) {
                productosAgotados = productosAgotados + 1;
            }

            if (cantidad > mayorStock) {
                mayorStock = cantidad;
                codigoMayor = productos[i][0];
            }
        }

        System.out.println("Stock Total = " + stockTotal);
        System.out.println("Productos Agotados = " + productosAgotados);
        System.out.println("Mayor Stock = " + mayorStock);
        System.out.println("Codigo Mayor Stock = " + codigoMayor);

        br.close();
    }

    public static int convertirAEntero(String valor) {
        if (valor == null) {
            return 0;
        }
        String limpio = valor.trim();
        if (limpio.isEmpty()) {
            return 0;
        }
        try {
            return Integer.parseInt(limpio);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
