using System;
class Problema_017 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int r = (n % 2 != 0) ? n * 2 : n * 3;
        Console.WriteLine("Resultado: " + r);
    }
}
