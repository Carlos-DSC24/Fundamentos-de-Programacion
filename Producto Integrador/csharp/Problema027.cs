using System;

class Problema027 {
    static void Main() {
        Console.Write("Operador: ");
        char op = Console.ReadLine()[0];
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        int r = op switch {
            '+' => n1 + n2,
            '-' => n1 - n2,
            '*' => n1 * n2,
            '/' => (n2 != 0) ? n1 / n2 : 0,
            _ => 0
        };
        Console.WriteLine("Resultado: " + r);
    }
}
