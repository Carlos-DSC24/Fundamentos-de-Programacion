using System;

class Problema094 {
    static void Main() {
        Console.Write("Palabra: ");
        string cad = Console.ReadLine().ToLower();
        char[] arr = cad.ToCharArray();
        Array.Reverse(arr);
        string inv = new string(arr);
        Console.WriteLine(cad == inv ? "ES PALINDROMO" : "NO ES PALINDROMO");
    }
}
