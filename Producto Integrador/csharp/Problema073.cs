using System;

class Problema073 {
    static void Main() {
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
        }
        int m = a[0];
        for (int i = 1; i < 5; i++) if (a[i] > m) m = a[i];
        Console.WriteLine("Mayor: " + m);
    }
}
