using System;

class Problema079 {
    static void Main() {
        int[] a = new int[5];
        int s = 0;
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
            s += a[i];
        }
        double p = s / 5.0;
        Console.WriteLine("Promedio: " + p);
    }
}
