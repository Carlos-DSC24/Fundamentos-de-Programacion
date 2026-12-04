using System;

class Problema030 {
    static void Main() {
        Console.Write("Mes: ");
        int m = int.Parse(Console.ReadLine());
        string e = m switch {
            1 or 2 or 3 => "VERANO",
            4 or 5 or 6 => "OTONO",
            7 or 8 or 9 => "INVIERNO",
            10 or 11 or 12 => "PRIMAVERA",
            _ => ""
        };
        Console.WriteLine("Estacion: " + e);
    }
}
