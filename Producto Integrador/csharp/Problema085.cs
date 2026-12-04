using System;

class Problema085 {
    static void Main() {
        int[,] a = new int[2, 2];
        int[,] b = new int[2, 2];
        int[,] s = new int[2, 2];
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
                s[f, c] = a[f, c] + b[f, c];
            }
        }
        Console.WriteLine("Matriz suma:");
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) Console.Write(s[f, c] + " ");
            Console.WriteLine();
        }
    }
}
