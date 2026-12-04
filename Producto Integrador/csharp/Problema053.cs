using System;

class Problema053 {
    static void Main() {
        Console.Write("Numero inicial: ");
        int ni = int.Parse(Console.ReadLine());
        Console.Write("Numero final: ");
        int nf = int.Parse(Console.ReadLine());
        int c = 0;
        for (int i = ni; i <= nf; i++) {
            if (i % 5 == 0) c++;
        }
        Console.WriteLine("Cantidad: " + c);
    }
}
