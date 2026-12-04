using System;

class Problema093 {
    static void Main() {
        Console.Write("Cadena: ");
        string cad = Console.ReadLine();
        char[] arr = cad.ToCharArray();
        Array.Reverse(arr);
        Console.WriteLine("Invertida: " + new string(arr));
    }
}
