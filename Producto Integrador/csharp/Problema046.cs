using System;

class Problema046 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int ni = 0;
        while (n > 0) {
            int d = n % 10;
            ni = (ni * 10) + d;
            n /= 10;
        }
        Console.WriteLine("Inverso: " + ni);
    }
}
