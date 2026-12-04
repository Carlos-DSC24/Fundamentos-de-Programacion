using System;

class Problema031 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        string r = n switch {
            1 => "I", 2 => "II", 3 => "III",
            4 => "IV", 5 => "V", 6 => "VI",
            7 => "VII", 8 => "VIII", 9 => "IX",
            10 => "X",
            _ => "NO VALIDO"
        };
        Console.WriteLine("Romano: " + r);
    }
}
