using System;

class Problema049 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        Console.Write("Base: ");
        int b = int.Parse(Console.ReadLine());
        string r = "SI PERTENECE";
        while (n > 0) {
            int d = n % 10;
            if (d >= b) {
                r = "NO PERTENECE";
                break;
            }
            n /= 10;
        }
        Console.WriteLine("Resultado: " + r);
    }
}
