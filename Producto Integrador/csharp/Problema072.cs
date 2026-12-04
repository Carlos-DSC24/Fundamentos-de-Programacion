using System;

class Problema072 {
    static void Main() {
        int[] a = new int[5];
        int s = 0;
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
            s += a[i];
        }
        Console.WriteLine("Suma: " + s);
    }
}
