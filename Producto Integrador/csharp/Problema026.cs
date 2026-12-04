using System;

class Problema026 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        string d = n switch {
            1 => "DOMINGO",
            2 => "LUNES",
            3 => "MARTES",
            4 => "MIERCOLES",
            5 => "JUEVES",
            6 => "VIERNES",
            7 => "SABADO",
            _ => ""
        };
        Console.WriteLine("Dia: " + d);
    }
}
