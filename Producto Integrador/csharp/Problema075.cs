using System;

class Problema075 {
    static void Main() {
        int[] a = new int[5];
        int cp = 0, ci = 0;
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
            if (a[i] % 2 == 0) cp++;
            else ci++;
        }
        Console.WriteLine("Pares: " + cp);
        Console.WriteLine("Impares: " + ci);
    }
}
