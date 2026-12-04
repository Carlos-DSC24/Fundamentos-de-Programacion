using System;
class Problema_002 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine() ?? "0");
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine() ?? "0");
        int c = n1 / n2;
        int r = n1 % n2;
        Console.WriteLine("Cociente: " + c);
        Console.WriteLine("Residuo: " + r);
    }
}
