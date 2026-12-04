using System;

class Problema099 {
    static int FibonacciRec(int n) => (n <= 1) ? n : FibonacciRec(n - 1) + FibonacciRec(n - 2);

    static void Main() {
        Console.Write("Posicion: ");
        int n = int.Parse(Console.ReadLine());
        Console.WriteLine("Fibonacci: " + FibonacciRec(n));
    }
}
