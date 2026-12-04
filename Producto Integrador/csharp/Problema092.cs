using System;

class Problema092 {
    static void Main() {
        Console.Write("Cadena: ");
        string cad = Console.ReadLine().ToLower();
        int v = 0;
        foreach (char c in cad) {
            if ("aeiou".Contains(c)) v++;
        }
        Console.WriteLine("Vocales: " + v);
    }
}
