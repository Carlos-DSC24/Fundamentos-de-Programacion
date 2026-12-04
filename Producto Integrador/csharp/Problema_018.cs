using System;
class Problema_018 {
    static void Main() {
        int[] v = new int[3];
        for (int i = 0; i < 3; i++) {
            Console.Write($"Numero {i + 1}: ");
            v[i] = int.Parse(Console.ReadLine() ?? "0");
        }
        Array.Sort(v);
        Console.WriteLine($"Orden ascendente: {v[0]}, {v[1]}, {v[2]}");
    }
}
