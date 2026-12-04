using System;
class Problema_009 {
    static void Main() {
        Console.Write("Radio: ");
        double r = double.Parse(Console.ReadLine() ?? "0");
        double a = 3.14159 * Math.Pow(r, 2);
        Console.WriteLine($"Area: {a:F4}");
    }
}
