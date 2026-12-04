using System;

class Problema083 {
    static void Main() {
        int[,] m = new int[2, 2];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                Console.Write($"Elemento [{f},{c}]: ");
                m[f, c] = int.Parse(Console.ReadLine());
            }
        }
        int may = m[0, 0];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                if (m[f, c] > may) may = m[f, c];
            }
        }
        Console.WriteLine("Mayor: " + may);
    }
}
