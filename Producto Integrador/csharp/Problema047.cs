using System;

class Problema047 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int t = n, ni = 0;
        while (t > 0) {
            int d = t % 10;
            ni = (ni * 10) + d;
            t /= 10;
        }
        string r = (n == ni) ? "ES CAPICUA" : "NO ES CAPICUA";
        Console.WriteLine("Resultado: " + r);
    }
}
