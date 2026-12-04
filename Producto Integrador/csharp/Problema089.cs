using System;

class Problema089 {
    static void Main() {
        int[,] a = new int[2, 2];
        int[,] b = new int[2, 2];
        int[,] p = new int[2, 2];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                Console.Write($"A[{f},{c}]: ");
                a[f, c] = int.Parse(Console.ReadLine());
            }
        }
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                Console.Write($"B[{f},{c}]: ");
                b[f, c] = int.Parse(Console.ReadLine());
            }
        }
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                for (int k = 0; k < 2; k++) p[f, c] += a[f, k] * b[k, c];
            }
        }
        Console.WriteLine("Matriz producto:");
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) Console.Write(p[f, c] + " ");
            Console.WriteLine();
        }
    }
}
