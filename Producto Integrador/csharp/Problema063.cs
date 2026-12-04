using System;

class Problema063 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int c = 0;
        for (int i = 1; i <= n; i++) if (n % i == 0) c++;
        Console.WriteLine("Cantidad divisores: " + c);
    }
}
