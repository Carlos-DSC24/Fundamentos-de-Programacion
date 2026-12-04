using System;
class Problema_015 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        Console.WriteLine("Resultado: " + ((n % 2 == 0) ? "PAR" : "IMPAR"));
    }
}
