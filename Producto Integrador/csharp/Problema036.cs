using System;

class Problema036 {
    static void Main() {
        Console.Write("Empresa (1/2/3): ");
        int e = int.Parse(Console.ReadLine());
        Console.Write("Producto (101/102/103): ");
        int p = int.Parse(Console.ReadLine());
        string c = (e, p) switch {
            (1, 101) => "EXCELENTE", (1, 102) => "BUENA", (1, 103) => "REGULAR",
            (2, 101) => "BUENA", (2, 102) => "REGULAR", (2, 103) => "MALA",
            (3, 101) => "REGULAR", (3, 102) => "MALA", (3, 103) => "PESIMA",
            _ => ""
        };
        Console.WriteLine("Calidad: " + c);
    }
}
