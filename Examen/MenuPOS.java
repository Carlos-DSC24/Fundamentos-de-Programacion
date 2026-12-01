package ExamenParcial2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class MenuPOS {

	public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        String[] opciones = {
            "Productos",
            "Punto de Venta",
            "Inventario",
            "Ventas",
            "Salida"
        };

        boolean salir = false;

        while (!salir) {
            MostrarMenu(opciones);
            String entrada = leerOpcionUsuario(br);

            if (esVacia(entrada)) {
                System.out.println("Error: La opcion no puede estar vacia.");
                continue;
            }

            int opcion = convertirOpcion(entrada);

            if (opcion < 1 || opcion > opciones.length) {
                System.out.println("Error: Opcion fuera de rango.");
                continue;
            }

            salir = ejecutarAccion(opcion);
        }

        br.close();
    }

    // Procedimiento solicitado: MostrarMenu(String opciones[])
    public static void MostrarMenu(String[] opciones) {
        System.out.println("=======================");
        System.out.println("TIENDA DE ABARROTES LA PEQUENA");
        for (int i = 0; i < opciones.length; i++) {
            System.out.println((i + 1) + ". " + opciones[i]);
        }
    }

    // Función para leer la entrada del usuario con BufferedReader
    public static String leerOpcionUsuario(BufferedReader br) throws IOException {
        System.out.print("Ingrese una opcion: ");
        String linea = br.readLine();
        if (linea == null) {
            return "";
        }
        return linea;
    }

    // Función para validar opción vacía
    public static boolean esVacia(String texto) {
        return texto == null || texto.trim().isEmpty();
    }

    // Función para convertir texto a número entero
    public static int convertirOpcion(String texto) {
        try {
            return Integer.parseInt(texto.trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    // Procedimiento / función para mostrar la salida según la opción seleccionada
    public static boolean ejecutarAccion(int opcion) {
        switch (opcion) {
            case 1:
                System.out.println("Menu Productos");
                return false;
            case 2:
                System.out.println("Menu Punto de Venta");
                return false;
            case 3:
                System.out.println("Menu Inventario");
                return false;
            case 4:
                System.out.println("Menu Ventas");
                return false;
            case 5:
                System.out.println("Salida del Sistema");
                return true;
            default:
                System.out.println("Error: Opcion fuera de rango.");
                return false;
        }
    }
}