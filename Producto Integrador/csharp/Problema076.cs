using System;

class Problema076 {
    static void Main() {
        int[] a = new int[5];
        for (int i = 0; i < 5; i++) {
            Console.Write("Numero " + (i + 1) + ": ");
            a[i] = int.Parse(Console.ReadLine());
        }
        Console.Write("Numero a buscar: ");
        int b = int.Parse(Console.ReadLine());
        int pos = -1;
        for (int i = 0; i < 5; i++) {
            if (a[i] == b) {
                pos = i;
                break;
            }
        }
        if (pos != -1) Console.WriteLine("Encontrado en posicion: " + pos);
        else Console.WriteLine("No encontrado");
    }
}
