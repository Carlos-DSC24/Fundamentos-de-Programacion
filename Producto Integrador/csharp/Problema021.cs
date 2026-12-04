using System;

class Problema021 {
    static void Main() {
        Console.Write("Temperatura: ");
        int t = int.Parse(Console.ReadLine());
        string c;
        if (t < 10) c = "FRIO";
        else if (t <= 20) c = "NUBLADO";
        else if (t <= 30) c = "CALOR";
        else c = "TROPICAL";
        Console.WriteLine("Clima: " + c);
    }
}
