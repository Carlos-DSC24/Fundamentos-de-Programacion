using System;
class Problema_007 {
    static void Main() {
        Console.Write("Ingrese N: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int s = (n * (n + 1)) / 2;
        Console.WriteLine("Suma: " + s);
    }
}
