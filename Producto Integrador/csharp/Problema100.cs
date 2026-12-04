using System;

class Problema100 {
    static long PotenciaRec(int b, int e) => (e == 0) ? 1 : b * PotenciaRec(b, e - 1);

    static void Main() {
        Console.Write("Base: ");
        int b = int.Parse(Console.ReadLine());
        Console.Write("Exponente: ");
        int e = int.Parse(Console.ReadLine());
        Console.WriteLine("Potencia: " + PotenciaRec(b, e));
    }
}
