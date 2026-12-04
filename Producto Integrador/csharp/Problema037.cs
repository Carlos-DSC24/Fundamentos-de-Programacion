using System;

class Problema037 {
    static void Main() {
        Console.Write("Dado 1: ");
        int d1 = int.Parse(Console.ReadLine());
        Console.Write("Dado 2: ");
        int d2 = int.Parse(Console.ReadLine());
        Console.Write("Dado 3: ");
        int d3 = int.Parse(Console.ReadLine());
        string r;
        if (d1 == 6 && d2 == 6 && d3 == 6) r = "ORO";
        else if ((d1 == 6 && d2 == 6) || (d1 == 6 && d3 == 6) || (d2 == 6 && d3 == 6)) r = "PLATA";
        else if (d1 == 6 || d2 == 6 || d3 == 6) r = "BRONCE";
        else r = "PERDIO";
        Console.WriteLine("Resultado: " + r);
    }
}
