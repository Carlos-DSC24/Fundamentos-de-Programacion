using System;

class Problema056 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        int c = 0;
        while (n1 >= n2) {
            n1 -= n2;
            c++;
        }
        Console.WriteLine("Cociente: " + c);
        Console.WriteLine("Residuo: " + n1);
    }
}
