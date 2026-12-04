package Capitulo3;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Capitulo3 {

	// --- 3.3.1. Función MostrarMenu ---
    public static String MostrarMenu(String[] opciones) {
        String cadena = "";
        int i = 0;
        while (i < opciones.length) {
            cadena += (i + 1) + ". " + opciones[i] + "\n";
            i++;
        }
        return cadena;
    }

    // Variante con for-each (sección 3.3.1)
    public static String MostrarMenuForEach(String[] opciones) {
        String cadena = "";
        for (String info : opciones) {
            cadena += info + "\n";
        }
        return cadena;
    }

    // --- 3.4.1. Función Dialogo ---
    public static String Dialogo(String texto) throws IOException {
        String cadena;
        System.out.print(texto + " : ");
        BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));
        cadena = lectura.readLine();
        return cadena;
    }

    // --- 3.4.2. Función DesplegarMenu ---
    public static String DesplegarMenu(String Titulo1, String[] menu) throws IOException {
        String cadena = Titulo1 + "\n\n";
        cadena = cadena + MostrarMenu(menu);
        cadena = cadena + "\nQue opcion deseas";
        return Dialogo(cadena);
    }

    // --- 3.5. Función Leer ---
    public static String Leer(String texto) throws IOException {
        String cadena = "";
        cadena = Dialogo(texto);
        if (cadena != null) {
            cadena = cadena.trim();
            if (cadena.isEmpty()) {
                cadena = null;
            }
        } else {
            cadena = null;
        }
        return cadena;
    }

    // --- 3.5.1. Función EsNumeroEntero ---
    public static boolean EsNumeroEntero(String dato) {
        if (dato == null || dato.isEmpty()) {
            return false;
        }
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    // --- 3.5.2. Función EsNumeroDouble ---
    public static boolean EsNumeroDouble(String dato) {
        if (dato == null || dato.isEmpty()) {
            return false;
        }
        boolean valido = false;
        for (char c : dato.toCharArray()) {
            if (!Character.isDigit(c)) {
                if (c == '.' && !valido) {
                    valido = true;
                } else {
                    return false;
                }
            }
        }
        return valido;
    }

    // --- 3.5.3. Función EvaluarNumerico ---
    public static boolean EvaluarNumerico(String dato, int tipo) {
        boolean valido = false;
        switch (tipo) {
            case 1:
                valido = EsNumeroEntero(dato);
                break;
            case 2:
                valido = EsNumeroDouble(dato);
                break;
            default:
                break;
        }
        return valido;
    }

    // --- 3.6.1. Función RellenarEspacios ---
    public static String RellenarEspacios(String dato, int tamano) {
        String cadena = dato;
        for (int ciclo = dato.length(); ciclo < tamano; ciclo++) {
            cadena = cadena + " ";
        }
        return cadena;
    }

    // Variante usando String.format (sección 3.6.1)
    public static String RellenarEspaciosFormato(String dato, int tamano) {
        return String.format("%-" + tamano + "s", dato);
    }

    // --- 3.6.2. Función IdTicketSiguiente ---
    public static String IdTicketSiguiente(String idticket) {
        String idticketnext = "";
        int num = Integer.parseInt(idticket.trim()) + 1;
        if (num < 10) {
            idticketnext = "00" + String.valueOf(num).trim();
        } else if ((num > 9) && (num < 100)) {
            idticketnext = "0" + String.valueOf(num).trim();
        } else {
            idticketnext = String.valueOf(num).trim();
        }
        return idticketnext;
    }

    // --- 3.6.3. Función ObtenerUltimaPosicion ---
    public static int ObtenerUltimaPosicion(String[][] matriz) {
        int ultimaPosicion = -1;
        for (int i = 0; i < matriz.length; i++) {
            if (matriz[i][0] != null && !matriz[i][0].isEmpty()) {
                ultimaPosicion = i;
            }
        }
        return ultimaPosicion;
    }

    // --- 3.7. Función Fecha ---
    public static String Fecha() {
        Date fecha = new Date();
        SimpleDateFormat formatodia = new SimpleDateFormat("dd-MM-yyyy");
        return formatodia.format(fecha);
    }

    // Método main de prueba para comprobar que compila y corre bien
    public static void main(String[] args) throws IOException {
        String[] opcionesPrueba = {"Productos", "Punto de Venta", "Inventario", "Ventas", "Salida"};
        String seleccion = DesplegarMenu("Menú de Prueba - Capítulo 3", opcionesPrueba);
        System.out.println("Seleccionaste: " + seleccion);
        System.out.println("Fecha actual: " + Fecha());
        System.out.println("Siguiente ticket después de 000: " + IdTicketSiguiente("000"));
        System.out.println("¿'123' es entero?: " + EsNumeroEntero("123"));
        System.out.println("¿'45.50' es double?: " + EsNumeroDouble("45.50"));
    }
}