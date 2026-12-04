using System;

class Problema045 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int m = 0;
        while (n > 0) {
            int d = n % 10;
            if (d > m) m = d;
            n /= 10;
        }
        Console.WriteLine("Digito mayor: " + m);
    }
}
