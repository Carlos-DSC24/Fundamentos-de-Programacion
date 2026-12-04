using System;

class Problema028 {
    static void Main() {
        Console.Write("Canal: ");
        int c = int.Parse(Console.ReadLine());
        string n = c switch {
            2 => "FRECUENCIA LATINA",
            4 => "AMERICA TELEVISION",
            5 => "PANAMERICANA TELEVISION",
            7 => "TV PERU",
            9 => "ANDINA DE TELEVISION",
            11 => "RED GLOBAL",
            13 => "URANIO 15",
            _ => "NO ES UN CANAL VALIDO"
        };
        Console.WriteLine("Nombre: " + n);
    }
}
