using System;

class Problema057 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int c = 0;
        do {
            n /= 10;
            c++;
        } while (n != 0);
        Console.WriteLine("Cantidad de cifras: " + c);
    }
}
