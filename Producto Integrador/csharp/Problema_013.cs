using System;
class Problema_013 {
    static void Main() {
        Console.Write("Caracter: ");
        char c = char.ToLower((Console.ReadLine() ?? " ")[0]);
        string r = (c=='a' || c=='e' || c=='i' || c=='o' || c=='u') ? "ES VOCAL" : "NO ES VOCAL";
        Console.WriteLine("Resultado: " + r);
    }
}
