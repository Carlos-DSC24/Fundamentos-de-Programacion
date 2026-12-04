using System;
class Problema_016 {
    static void Main() {
        Console.Write("Numero 1: "); int n1 = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Numero 2: "); int n2 = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Numero 3: "); int n3 = int.Parse(Console.ReadLine() ?? "0");
        int m = Math.Max(n1, Math.Max(n2, n3));
        Console.WriteLine("Mayor: " + m);
    }
}
