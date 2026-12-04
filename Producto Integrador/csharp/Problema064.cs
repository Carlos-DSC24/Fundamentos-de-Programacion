using System;

class Problema064 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int s = 0;
        for (int i = 1; i <= n / 2; i++) if (n % i == 0) s += i;
        string r = (n == s && n > 0) ? "ES PERFECTO" : "NO ES PERFECTO";
        Console.WriteLine("Resultado: " + r);
    }
}
