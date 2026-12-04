using System;

class Problema090 {
    static void Main() {
        int[,] m = new int[3, 3];
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                Console.Write($"M[{f},{c}]: ");
                m[f, c] = int.Parse(Console.ReadLine());
            }
        }
        bool sim = true;
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                if (m[f, c] != m[c, f]) sim = false;
            }
        }
        Console.WriteLine(sim ? "ES SIMETRICA" : "NO ES SIMETRICA");
    }
}
