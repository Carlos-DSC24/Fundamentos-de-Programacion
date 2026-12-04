using System;

class Problema060 {
    static void Main() {
        Console.Write("Numero 1: ");
        int n1 = int.Parse(Console.ReadLine());
        Console.Write("Numero 2: ");
        int n2 = int.Parse(Console.ReadLine());
        int s1 = 0, s2 = 0;
        for (int i = 1; i <= n1 / 2; i++) if (n1 % i == 0) s1 += i;
        for (int i = 1; i <= n2 / 2; i++) if (n2 % i == 0) s2 += i;
        string r = (n1 == s2 && n2 == s1) ? "SON AMIGOS" : "NO SON AMIGOS";
        Console.WriteLine("Resultado: " + r);
    }
}
