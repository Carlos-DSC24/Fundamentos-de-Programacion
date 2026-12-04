using System;

class Problema082 {
    static void Main() {
        int[,] m = new int[2, 2];
        int s = 0;
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 2; c++) {
                Console.Write($"Elemento [{f},{c}]: ");
                m[f, c] = int.Parse(Console.ReadLine());
                s += m[f, c];
            }
        }
        Console.WriteLine("Suma matriz: " + s);
    }
}
