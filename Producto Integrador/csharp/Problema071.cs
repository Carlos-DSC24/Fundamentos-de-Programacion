using System;

class Problema071 {
    static void Main() {
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
        }
        for (int i = 0; i < 5; i++) {
            Console.WriteLine(a[i]);
        }
    }
}
