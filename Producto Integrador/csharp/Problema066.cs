using System;

class Problema066 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        int a = n1, b = n2;
        while (b != 0) {
            int r = a % b;
            a = b;
            b = r;
        }
        int mcm = (n1 * n2) / a;
        Console.WriteLine("MCM: " + mcm);
    }
}
