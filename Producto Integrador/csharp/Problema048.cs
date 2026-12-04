using System;

class Problema048 {
    static void Main() {
        Console.Write("Numero base 10: ");
        int n = int.Parse(Console.ReadLine());
        Console.Write("Base destino: ");
        int b = int.Parse(Console.ReadLine());
        int nb = 0, p = 1;
        while (n > 0) {
            int d = n % b;
            nb += d * p;
            p *= 10;
            n /= b;
        }
        Console.WriteLine("Numero convertido: " + nb);
    }
}
