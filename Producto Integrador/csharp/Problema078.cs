using System;

class Problema078 {
    static void Main() {
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
        }
        Console.WriteLine("Arreglo invertido:");
        for (int i = 4; i >= 0; i--) Console.WriteLine(a[i]);
    }
}
