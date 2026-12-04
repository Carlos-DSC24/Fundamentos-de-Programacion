using System;

class Problema040 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        string[] miles = {"", "M", "MM", "MMM"};
        string[] centenas = {"", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"};
        string[] decenas = {"", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"};
        string[] unidades = {"", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"};
        string r = miles[n / 1000] + centenas[(n % 1000) / 100] + decenas[(n % 100) / 10] + unidades[n % 10];
        Console.WriteLine("Romano: " + r);
    }
}
