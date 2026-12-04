using System;

class Problema042 {
    static void Main() {
        Console.Write("Numero inicial: ");
        int ni = int.Parse(Console.ReadLine());
        Console.Write("Numero final: ");
        int nf = int.Parse(Console.ReadLine());
        int cp = 0, cn = 0, i = ni;
        while (i <= nf) {
            if (i > 0) cp++;
            else if (i < 0) cn++;
            i++;
        }
        Console.WriteLine("Cantidad positivos: " + cp);
        Console.WriteLine("Cantidad negativos: " + cn);
    }
}
