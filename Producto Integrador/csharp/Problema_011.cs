using System;
class Problema_011 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine() ?? "0");
        int m = (n1 > n2) ? n1 : n2;
        Console.WriteLine("Mayor: " + m);
    }
}
