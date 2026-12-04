using System;

class Problema067 {
    static void Main() {
        Console.Write("Cantidad de terminos: ");
        int n = int.Parse(Console.ReadLine());
        int a = 0, b = 1;
        for (int i = 1; i <= n; i++) {
            Console.WriteLine(a);
            int c = a + b;
            a = b;
            b = c;
        }
    }
}
