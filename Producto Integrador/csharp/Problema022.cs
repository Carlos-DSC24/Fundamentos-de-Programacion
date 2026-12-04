using System;

class Problema022 {
    static void Main() {
        const double DG = 0.15, DA = 0.2, RG = 0.1, RA = 0.05;
        Console.Write("Monto de compra: ");
        double mc = double.Parse(Console.ReadLine());
        Console.Write("Tipo de cliente (G/A): ");
        char tc = Console.ReadLine()[0];
        Console.Write("Forma de pago (C/P): ");
        char fp = Console.ReadLine()[0];
        double m, tp;
        if (tc == 'G') {
            if (fp == 'C') {
                m = mc * DG; tp = mc - m;
                Console.WriteLine("Descuento 15%: " + m);
            } else {
                m = mc * RG; tp = mc + m;
                Console.WriteLine("Recargo 10%: " + m);
            }
        } else {
            if (fp == 'C') {
                m = mc * DA; tp = mc - m;
                Console.WriteLine("Descuento 20%: " + m);
            } else {
                m = mc * RA; tp = mc + m;
                Console.WriteLine("Recargo 5%: " + m);
            }
        }
        Console.WriteLine("Total a pagar: " + tp);
    }
}
