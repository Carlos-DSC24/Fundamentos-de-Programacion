using System;
class Problema_003 {
    static void Main() {
        Console.Write("Valor de venta: ");
        double vv = double.Parse(Console.ReadLine() ?? "0");
        double igv = vv * 0.19;
        double pv = vv + igv;
        Console.WriteLine($"IGV: {igv:F2}");
        Console.WriteLine($"Precio de venta: {pv:F2}");
    }
}
