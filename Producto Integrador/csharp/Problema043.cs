using System;

class Problema043 {
    static void Main() {
        Console.Write("Numero inicial: ");
        int ni = int.Parse(Console.ReadLine());
        Console.Write("Numero final: ");
        int nf = int.Parse(Console.ReadLine());
        int c = 0, i = ni;
        while (i <= nf) {
            if (i % 5 == 0) c++;
            i++;
        }
        Console.WriteLine("Cantidad: " + c);
    }
}
