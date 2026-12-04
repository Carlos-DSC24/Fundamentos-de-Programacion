using System;

class Problema038 {
    static void Main() {
        Console.Write("Dia: ");
        int d = int.Parse(Console.ReadLine());
        Console.Write("Mes: ");
        int m = int.Parse(Console.ReadLine());
        Console.Write("Ano: ");
        int a = int.Parse(Console.ReadLine());
        string ml = m switch {
            1 => "Enero", 2 => "Febrero", 3 => "Marzo",
            4 => "Abril", 5 => "Mayo", 6 => "Junio",
            7 => "Julio", 8 => "Agosto", 9 => "Septiembre",
            10 => "Octubre", 11 => "Noviembre", 12 => "Diciembre",
            _ => ""
        };
        Console.WriteLine($"{d} de {ml} de {a}");
    }
}
