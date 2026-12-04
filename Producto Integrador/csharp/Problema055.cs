using System;

class Problema055 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        long f = 1;
        for (int i = 1; i <= n; i++) f *= i;
        Console.WriteLine("Factorial: " + f);
    }
}
