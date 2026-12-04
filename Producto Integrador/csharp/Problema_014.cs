using System;
class Problema_014 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        string r = (n % 3 == 0 && n % 5 == 0) ? "ES MULTIPLO DE 3 Y 5" : "NO ES MULTIPLO DE 3 Y 5";
        Console.WriteLine("Resultado: " + r);
    }
}
