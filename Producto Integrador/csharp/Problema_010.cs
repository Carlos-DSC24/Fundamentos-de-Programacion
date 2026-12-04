using System;
class Problema_010 {
    static void Main() {
        Console.Write("Tiempo en segundos: ");
        int t = int.Parse(Console.ReadLine() ?? "0");
        int h = t / 3600;
        t %= 3600;
        int m = t / 60;
        int s = t % 60;
        Console.WriteLine("Horas: " + h);
        Console.WriteLine("Minutos: " + m);
        Console.WriteLine("Segundos: " + s);
    }
}
