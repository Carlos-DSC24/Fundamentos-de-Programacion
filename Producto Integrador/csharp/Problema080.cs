using System;

class Problema080 {
    static void Main() {
        int[] a = new int[5];
        int c = 0;
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
            if (a[i] > 0) c++;
        }
        double p = (c * 100.0) / 5.0;
        Console.WriteLine("Porcentaje positivos: " + p + "%");
    }
}
