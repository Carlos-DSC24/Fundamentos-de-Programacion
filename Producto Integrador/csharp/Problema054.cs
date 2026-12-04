using System;

class Problema054 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int s = 0;
        for (int i = 1; i <= n; i++) s += i * 2;
        Console.WriteLine("Suma: " + s);
    }
}
