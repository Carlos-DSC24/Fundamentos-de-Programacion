using System;

class Problema069 {
    static void Main() {
        Console.Write("Terminos: ");
        int n = int.Parse(Console.ReadLine());
        double e = 1.0;
        long f = 1;
        for (int i = 1; i <= n; i++) {
            f *= i;
            e += 1.0 / f;
        }
        Console.WriteLine("Valor de e: " + e);
    }
}
