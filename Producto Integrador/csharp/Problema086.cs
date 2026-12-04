using System;

class Problema086 {
    static void Main() {
        int[,] m = new int[2, 3];
        int[,] t = new int[3, 2];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 3; c++) {
                Console.Write($"M[{f},{c}]: ");
                m[f, c] = int.Parse(Console.ReadLine());
                t[c, f] = m[f, c];
            }
        }
        Console.WriteLine("Matriz transpuesta:");
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 2; c++) Console.Write(t[f, c] + " ");
            Console.WriteLine();
        }
    }
}
