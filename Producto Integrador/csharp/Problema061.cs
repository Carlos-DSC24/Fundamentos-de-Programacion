using System;

class Problema061 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        int p = 0;
        for (int i = 1; i <= n2; i++) p += n1;
        Console.WriteLine("Producto: " + p);
    }
}
