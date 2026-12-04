using System;

class Problema050 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        Console.Write("Base origen: ");
        int b = int.Parse(Console.ReadLine());
        int n10 = 0, p = 1;
        while (n > 0) {
            int d = n % 10;
            n10 += d * p;
            p *= b;
            n /= 10;
        }
        Console.WriteLine("Numero base 10: " + n10);
    }
}
