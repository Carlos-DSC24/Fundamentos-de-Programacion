using System;

class Problema044 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int c = 0;
        while (n > 0) {
            int d = n % 10;
            if (d % 2 == 0) c++;
            n /= 10;
        }
        Console.WriteLine("Cantidad digitos pares: " + c);
    }
}
