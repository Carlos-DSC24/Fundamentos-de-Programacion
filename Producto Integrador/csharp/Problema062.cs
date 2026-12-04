using System;

class Problema062 {
    static void Main() {
        Console.Write("Base: ");
        int b = int.Parse(Console.ReadLine());
        Console.Write("Exponente: ");
        int e = int.Parse(Console.ReadLine());
        long p = 1;
        for (int i = 1; i <= e; i++) p *= b;
        Console.WriteLine("Potencia: " + p);
    }
}
