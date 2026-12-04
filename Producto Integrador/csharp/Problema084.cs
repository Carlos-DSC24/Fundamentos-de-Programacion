using System;

class Problema084 {
    static void Main() {
        int[,] m = new int[3, 3];
        for (int f = 0; f < 3; f++) {
            for (int c = 0; c < 3; c++) {
                Console.Write($"Elemento [{f},{c}]: ");
                m[f, c] = int.Parse(Console.ReadLine());
            }
        }
        int s = 0;
        for (int f = 0; f < 3; f++) s += m[f, f];
        Console.WriteLine("Suma diagonal principal: " + s);
    }
}
