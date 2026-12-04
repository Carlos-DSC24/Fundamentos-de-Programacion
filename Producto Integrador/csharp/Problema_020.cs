using System;
class Problema_020 {
    static void Main() {
        Console.Write("Consumo: ");
        double c = double.Parse(Console.ReadLine() ?? "0");
        double d = (c <= 100.0) ? c * 0.10 : (c <= 200.0) ? c * 0.20 : c * 0.30;
        double i = (c - d) * 0.19;
        double p = c - d + i;
        Console.WriteLine($"Descuento: {d:F2}
Impuesto: {i:F2}
Importe a pagar: {p:F2}");
    }
}
