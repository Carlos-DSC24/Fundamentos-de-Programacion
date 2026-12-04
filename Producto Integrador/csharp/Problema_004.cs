using System;
class Problema_004 {
    static void Main() {
        Console.Write("Base (a): ");
        int a = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Exponente (n): ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        long p = (long)Math.Pow(a, n);
        Console.WriteLine("Potencia: " + p);
    }
}
