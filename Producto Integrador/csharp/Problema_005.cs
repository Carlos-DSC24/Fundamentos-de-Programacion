using System;
class Problema_005 {
    static void Main() {
        Console.Write("Numero (a): ");
        double a = double.Parse(Console.ReadLine() ?? "0");
        Console.Write("Indice (n): ");
        double n = double.Parse(Console.ReadLine() ?? "1");
        double r = Math.Pow(a, 1.0 / n);
        Console.WriteLine($"Raiz: {r:F4}");
    }
}
