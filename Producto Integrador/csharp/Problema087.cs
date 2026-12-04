using System;

class Problema087 {
    static void Main() {
        int[,] m = new int[2, 3];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 3; c++) {
                Console.Write($"M[{f},{c}]: ");
                m[f, c] = int.Parse(Console.ReadLine());
            }
        }
        for (int f = 0; f < 2; f++) {
            int sf = 0;
            for (int c = 0; c < 3; c++) sf += m[f, c];
            Console.WriteLine($"Suma fila {f}: {sf}");
        }
    }
}
