using System;

class Problema059 {
    static void Main() {
        Console.Write("Numero: ");
        int n = int.Parse(Console.ReadLine());
        int c = 0;
        for (int i = 2; i <= n; i++) {
            bool flag = true;
            for (int j = 2; j <= i / 2; j++) {
                if (i % j == 0) {
                    flag = false;
                    break;
                }
            }
            if (flag) c++;
        }
        Console.WriteLine("Cantidad de primos: " + c);
    }
}
