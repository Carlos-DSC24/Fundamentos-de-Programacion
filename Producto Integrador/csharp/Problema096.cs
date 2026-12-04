using System;

class Problema096 {
    static int Sumar(int a, int b) => a + b;

    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        Console.WriteLine("Suma: " + Sumar(n1, n2));
    }
}
