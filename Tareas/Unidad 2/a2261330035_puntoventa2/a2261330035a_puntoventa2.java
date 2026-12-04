package a2261330035_puntoventa2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;

public class a2261330035a_puntoventa2 {
	// ==========================================
    // FUNCIONES DE APOYO (CAPÍTULO 3)
    // ==========================================

    public static String MostrarMenu(String[] opciones) {
        String cadena = "";
        int i = 0;
        while (i < opciones.length) {
            cadena += opciones[i] + "\n";
            i++;
        }
        return cadena;
    }

    public static String Dialogo(String texto) throws IOException {
        String cadena;
        System.out.print(texto + " : ");
        BufferedReader lectura = new BufferedReader(new InputStreamReader(System.in));
        cadena = lectura.readLine();
        return cadena;
    }

    public static String DesplegarMenu(String titulo, String[] menu) throws IOException {
        String cadena = "=================================\n"
                + titulo + "\n"
                + "=================================\n"
                + MostrarMenu(menu)
                + "\nSelecciona una opción";
        return Dialogo(cadena);
    }

    public static String Leer(String texto) throws IOException {
        String cadena = Dialogo(texto);
        if (cadena != null) {
            cadena = cadena.trim();
            if (cadena.isEmpty()) {
                cadena = null;
            }
        }
        return cadena;
    }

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

    public static String Fecha() {
        Date fecha = new Date();
        SimpleDateFormat formatodia = new SimpleDateFormat("dd/MM/yyyy");
        return formatodia.format(fecha);
    }

    // ==========================================
    // MENÚS DEL SISTEMA POS (CAPÍTULO 4 + puntodeventa2)
    // Solo navegación de menús (sin lógica operativa)
    // ==========================================

    // 1. Categorías
    public static void MenuCategorias() throws IOException {
        String[] opciones = {
            "1. Alta de Categorías",
            "2. Modificación de Categorías",
            "3. Listado de Categorías",
            "4. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("GESTIÓN DE CATEGORÍAS", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Alta de Categorías]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Modificación de Categorías]");
                        break;
                    case "3":
                        System.out.println("[Operando menú: Listado de Categorías]");
                        break;
                    case "4":
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("4"));
    }

    // 2. Productos
    public static void MenuProductos() throws IOException {
        String[] opciones = {
            "1. Agregar Producto",
            "2. Modificar Producto",
            "3. Listado de Productos",
            "4. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("GESTIÓN DE PRODUCTOS", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Agregar Producto]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Modificar Producto]");
                        break;
                    case "3":
                        System.out.println("[Operando menú: Listado de Productos]");
                        break;
                    case "4":
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("4"));
    }

    // 3. Punto de Venta
    public static void MenuPuntoVenta(String idticket) throws IOException {
        String siguienteTicket = IdTicketSiguiente(idticket);
        String fechaActual = Fecha();
        String encabezado = "PUNTO DE VENTA\n"
                + "Ticket del día: " + siguienteTicket + "\n"
                + "Fecha: " + fechaActual + "\n"
                + "--- Detalle del Ticket ---\n"
                + "Cant. Producto   P. Unit.   Importe\n"
                + "Subtotal: $0.00 | Impuestos: $0.00 | TOTAL: $0.00";
        String[] opciones = {
            "1. Agregar Producto",
            "2. Eliminar Producto",
            "3. Pagar Ticket",
            "4. Cancelar Venta (Salir)"
        };
        String opcion;
        do {
            opcion = DesplegarMenu(encabezado, opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Agregar Producto al Ticket]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Eliminar Producto del Ticket]");
                        break;
                    case "3":
                        System.out.println("[Operando menú: Pagar Ticket]");
                        break;
                    case "4":
                        System.out.println("Saliendo del Punto de Venta...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("4"));
    }

    // 4. Inventario
    public static void MenuInventario() throws IOException {
        String[] opciones = {
            "1. Agregar Stock (Entrada de Almacén)",
            "2. Ajustar/Eliminar Stock (Salida/Baja)",
            "3. Listado de Inventario",
            "4. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("GESTIÓN DE INVENTARIOS", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Agregar Stock]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Ajustar/Eliminar Stock]");
                        break;
                    case "3":
                        System.out.println("[Operando menú: Listado de Inventario]");
                        break;
                    case "4":
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("4"));
    }

    // 5. Ventas y Reportes
    public static void MenuReportes() throws IOException {
        String[] opciones = {
            "1. Reporte de Ventas (Corte de Caja)",
            "2. Reporte de Productos Más Vendidos",
            "3. Reporte de Valor de Inventario",
            "4. Reporte de Impuestos Cobrados",
            "5. Reporte de Devoluciones",
            "6. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("MÓDULO DE REPORTES", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Reporte de Ventas]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Reporte de Productos Más Vendidos]");
                        break;
                    case "3":
                        System.out.println("[Operando menú: Reporte de Valor de Inventario]");
                        break;
                    case "4":
                        System.out.println("[Operando menú: Reporte de Impuestos Cobrados]");
                        break;
                    case "5":
                        System.out.println("[Operando menú: Reporte de Devoluciones]");
                        break;
                    case "6":
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("6"));
    }

    // 6. Gestión de Impuestos
    public static void MenuImpuestos() throws IOException {
        String[] opciones = {
            "1. Alta de Impuesto",
            "2. Modificación de Impuesto",
            "3. Listado de Impuestos",
            "4. Asignar Impuestos a Categorías",
            "5. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("GESTIÓN DE IMPUESTOS", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Alta de Impuesto]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Modificación de Impuesto]");
                        break;
                    case "3":
                        System.out.println("[Operando menú: Listado de Impuestos]");
                        break;
                    case "4":
                        System.out.println("[Operando menú: Asignar Impuestos a Categorías]");
                        break;
                    case "5":
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("5"));
    }

    // 7. Devoluciones
    public static void MenuDevoluciones() throws IOException {
        String[] opciones = {
            "1. Realizar Devolución (Cancelar Ticket Pagado)",
            "2. Listado de Devoluciones",
            "3. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("GESTIÓN DE DEVOLUCIONES", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Realizar Devolución]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Listado de Devoluciones]");
                        break;
                    case "3":
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("3"));
    }

    // 8. Proveedores
    public static void MenuProveedores() throws IOException {
        String[] opciones = {
            "1. Alta de Proveedor",
            "2. Modificación de Proveedor",
            "3. Listado de Proveedores",
            "4. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("GESTIÓN DE PROVEEDORES", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        System.out.println("[Operando menú: Alta de Proveedor]");
                        break;
                    case "2":
                        System.out.println("[Operando menú: Modificación de Proveedor]");
                        break;
                    case "3":
                        System.out.println("[Operando menú: Listado de Proveedores]");
                        break;
                    case "4":
                        System.out.println("Regresando al menú principal...");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("4"));
    }

    // Menú Principal (9 opciones del PDF)
    public static void MenuPrincipal() throws IOException {
        String[] opciones = {
            "1. Categorías",
            "2. Productos",
            "3. Punto de Venta",
            "4. Inventario",
            "5. Ventas y Reportes",
            "6. Gestión de Impuestos",
            "7. Devoluciones",
            "8. Proveedores",
            "9. Salida"
        };
        String opcion;
        do {
            opcion = DesplegarMenu("TIENDA DE ABARROTES LA PEQUEÑA", opciones);
            if (opcion == null) {
                System.out.println("Opción incorrecta.");
            } else {
                switch (opcion.trim()) {
                    case "1":
                        MenuCategorias();
                        break;
                    case "2":
                        MenuProductos();
                        break;
                    case "3":
                        MenuPuntoVenta("000");
                        break;
                    case "4":
                        MenuInventario();
                        break;
                    case "5":
                        MenuReportes();
                        break;
                    case "6":
                        MenuImpuestos();
                        break;
                    case "7":
                        MenuDevoluciones();
                        break;
                    case "8":
                        MenuProveedores();
                        break;
                    case "9":
                        System.out.println("Salida del sistema.");
                        break;
                    default:
                        System.out.println("No existe esta opción.");
                        break;
                }
            }
        } while (opcion == null || !opcion.trim().equals("9"));
    }

    public static void main(String[] args) throws IOException {
        MenuPrincipal();
    }
}