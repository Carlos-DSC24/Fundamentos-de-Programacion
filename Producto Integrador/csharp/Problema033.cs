using System;

class Problema033 {
    static void Main() {
        Console.Write("Colegio (N/P): ");
        char c = Console.ReadLine()[0];
        Console.Write("Nivel (A/B/C): ");
        char n = Console.ReadLine()[0];
        int p = (c, n) switch {
            ('N', 'A') => 300, ('N', 'B') => 200, ('N', 'C') => 100,
            ('P', 'A') => 400, ('P', 'B') => 300, ('P', 'C') => 200,
            _ => 0
        };
        Console.WriteLine("Importe a pagar: " + p);
    }
}
