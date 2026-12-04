using System;

class Problema035 {
    static void Main() {
        Console.Write("Mes: ");
        int m = int.Parse(Console.ReadLine());
        Console.Write("Ano: ");
        int a = int.Parse(Console.ReadLine());
        int feb = ((a % 4 == 0) && (a % 100 != 0 || a % 400 == 0)) ? 29 : 28;
        (int d, string ml) = m switch {
            1 => (31, "Enero"), 2 => (feb, "Febrero"), 3 => (31, "Marzo"),
            4 => (30, "Abril"), 5 => (31, "Mayo"), 6 => (30, "Junio"),
            7 => (31, "Julio"), 8 => (31, "Agosto"), 9 => (30, "Septiembre"),
            10 => (31, "Octubre"), 11 => (30, "Noviembre"), 12 => (31, "Diciembre"),
            _ => (0, "")
        };
        Console.WriteLine("Mes: " + ml);
        Console.WriteLine("Dias: " + d);
    }
}
