using System;

class Problema039 {
    static void Main() {
        Console.Write("Dia: ");
        int d = int.Parse(Console.ReadLine());
        Console.Write("Mes: ");
        int m = int.Parse(Console.ReadLine());
        Console.Write("Ano: ");
        int a = int.Parse(Console.ReadLine());
        int dmax = m switch {
            1 or 3 or 5 or 7 or 8 or 10 or 12 => 31,
            4 or 6 or 9 or 11 => 30,
            2 => ((a % 4 == 0) && (a % 100 != 0 || a % 400 == 0)) ? 29 : 28,
            _ => 30
        };
        d++;
        if (d > dmax) {
            d = 1; m++;
            if (m == 13) { m = 1; a++; }
        }
        Console.WriteLine("Dia: " + d);
        Console.WriteLine("Mes: " + m);
        Console.WriteLine("Ano: " + a);
    }
}
