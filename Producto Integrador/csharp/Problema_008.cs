using System;
class Problema_008 {
    static void Main() {
        Console.Write("Capital: ");
        double c = double.Parse(Console.ReadLine() ?? "0");
        Console.Write("Tasa de interes (%): ");
        double r = double.Parse(Console.ReadLine() ?? "0");
        Console.Write("Tiempo: ");
        double t = double.Parse(Console.ReadLine() ?? "0");
        double m = Math.Pow(1 + r / 100.0, t) * c;
        double i = m - c;
        Console.WriteLine($"Interes: {i:F2}");
        Console.WriteLine($"Monto: {m:F2}");
    }
}
