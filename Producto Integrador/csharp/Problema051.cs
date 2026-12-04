using System;

class Problema051 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int s = 0;
        for (int i = 1; i <= n; i++) s += i;
        Console.WriteLine("Suma: " + s);
    }
}
