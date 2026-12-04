using System;

class Problema023 {
    static void Main() {
        Console.Write("a: ");
        double a = double.Parse(Console.ReadLine());
        Console.Write("b: ");
        double b = double.Parse(Console.ReadLine());
        double x = (a != 0) ? -b / a : 0;
        Console.WriteLine("x: " + x);
    }
}
