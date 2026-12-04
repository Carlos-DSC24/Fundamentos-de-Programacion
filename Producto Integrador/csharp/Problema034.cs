using System;

class Problema034 {
    static void Main() {
        Console.Write("Puntaje: ");
        int p = int.Parse(Console.ReadLine());
        string c = p switch {
            <= 39 => "Sin premio",
            <= 69 => "Un polo",
            <= 89 => "Una gorra",
            _ => "Una mochila"
        };
        Console.WriteLine("Premio: " + c);
    }
}
