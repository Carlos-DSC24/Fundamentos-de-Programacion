using System;
class Problema_006 {
    static void Main() {
        Console.Write("Numero de 5 digitos: ");
        int n = int.Parse(Console.ReadLine() ?? "0");
        int ni = 0;
        for (int i = 0; i < 4; i++) {
            ni = ni * 10 + (n % 10);
            n /= 10;
        }
        ni = ni * 10 + n;
        Console.WriteLine("Inverso: " + ni);
    }
}
