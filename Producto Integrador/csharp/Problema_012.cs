using System;
class Problema_012 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        string r = (n > 0) ? "POSITIVO" : (n < 0) ? "NEGATIVO" : "NEUTRO";
        Console.WriteLine("Resultado: " + r);
    }
}
