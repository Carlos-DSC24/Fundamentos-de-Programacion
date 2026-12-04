using System;

class Problema070 {
    static void Main() {
        Console.Write("Terminos: ");
        int n = int.Parse(Console.ReadLine());
        double pi = 0.0;
        int sig = 1;
        for (int i = 1; i <= n; i++) {
            pi += sig * (4.0 / (2 * i - 1));
            sig *= -1;
        }
        Console.WriteLine("Valor de PI: " + pi);
    }
}
