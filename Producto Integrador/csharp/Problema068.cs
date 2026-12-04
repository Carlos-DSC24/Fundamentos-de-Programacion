using System;

class Problema068 {
    static void Main() {
        Console.Write("Cantidad de terminos: ");
        int n = int.Parse(Console.ReadLine());
        int a = 0, b = 1, s = 0;
        for (int i = 1; i <= n; i++) {
            s += a;
            int c = a + b;
            a = b;
            b = c;
        }
        Console.WriteLine("Suma Fibonacci: " + s);
    }
}
