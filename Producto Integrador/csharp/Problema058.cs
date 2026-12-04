using System;

class Problema058 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        bool flag = n > 1;
        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0) {
                flag = false;
                break;
            }
        }
        string r = flag ? "ES PRIMO" : "NO ES PRIMO";
        Console.WriteLine("Resultado: " + r);
    }
}
