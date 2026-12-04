using System;

class Problema098 {
    static long FactorialRec(int n) => (n <= 1) ? 1 : n * FactorialRec(n - 1);

    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        Console.WriteLine("Factorial: " + FactorialRec(n));
    }
}
