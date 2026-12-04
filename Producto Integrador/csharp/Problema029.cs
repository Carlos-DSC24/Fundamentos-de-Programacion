using System;

class Problema029 {
    static void Main() {
        Console.Write("Mes: ");
        int m = int.Parse(Console.ReadLine());
        string l = m switch {
            1 => "ENERO", 2 => "FEBRERO", 3 => "MARZO",
            4 => "ABRIL", 5 => "MAYO", 6 => "JUNIO",
            7 => "JULIO", 8 => "AGOSTO", 9 => "SEPTIEMBRE",
            10 => "OCTUBRE", 11 => "NOVIEMBRE", 12 => "DICIEMBRE",
            _ => "NO ES MES VALIDO"
        };
        Console.WriteLine("Mes en letras: " + l);
    }
}
