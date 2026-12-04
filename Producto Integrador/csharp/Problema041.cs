using System;

class Problema041 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int s = 0, i = 1;
        while (i <= n) {
            s += i;
            i++;
        }
        Console.WriteLine("Suma: " + s);
    }
}
