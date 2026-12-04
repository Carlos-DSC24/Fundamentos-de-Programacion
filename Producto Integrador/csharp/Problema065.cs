using System;

class Problema065 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        while (n2 != 0) {
            int r = n1 % n2;
            n1 = n2;
            n2 = r;
        }
        Console.WriteLine("MCD: " + n1);
    }
}
