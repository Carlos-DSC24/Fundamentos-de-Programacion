using System;

class Problema097 {
    static int MayorDeDos(int a, int b) => (a > b) ? a : b;

    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        Console.WriteLine("Mayor: " + MayorDeDos(n1, n2));
    }
}
