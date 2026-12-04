using System;

class Problema088 {
    static void Main() {
        int[,] m = new int[2, 3];
        for (int f = 0; f < 2; f++) {
            for (int c = 0; c < 3; c++) {
                Console.Write($"M[{f},{c}]: ");
                m[f, c] = int.Parse(Console.ReadLine());
            }
        }
        for (int c = 0; c < 3; c++) {
            int scol = 0;
            for (int f = 0; f < 2; f++) scol += m[f, c];
            Console.WriteLine($"Suma columna {c}: {scol}");
        }
    }
}
