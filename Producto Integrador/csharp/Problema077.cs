using System;

class Problema077 {
    static void Main() {
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int aux = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = aux;
                }
            }
        }
        Console.WriteLine("Arreglo ordenado:");
        for (int i = 0; i < 5; i++) Console.WriteLine(a[i]);
    }
}
