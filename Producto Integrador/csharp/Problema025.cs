using System;

class Problema025 {
    static void Main() {
        Console.Write("Hora: ");
        int h = int.Parse(Console.ReadLine());
        Console.Write("Minuto: ");
        int m = int.Parse(Console.ReadLine());
        Console.Write("Segundo: ");
        int s = int.Parse(Console.ReadLine());
        s++;
        if (s == 60) {
            s = 0; m++;
            if (m == 60) {
                m = 0; h++;
                if (h == 24) h = 0;
            }
        }
        Console.WriteLine("Hora: " + h);
        Console.WriteLine("Minuto: " + m);
        Console.WriteLine("Segundo: " + s);
    }
}
