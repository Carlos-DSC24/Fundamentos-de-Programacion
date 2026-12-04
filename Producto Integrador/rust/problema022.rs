use std::io::{self, Write};

fn main() {
    const DG: f64 = 0.15;
    const DA: f64 = 0.2;
    const RG: f64 = 0.1;
    const RA: f64 = 0.05;
    let mut entrada = String::new();
    print!("Monto de compra: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mc: f64 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Tipo de cliente (G/A): ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let tc = entrada.trim().chars().next().unwrap();

    entrada.clear();
    print!("Forma de pago (C/P): ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let fp = entrada.trim().chars().next().unwrap();

    let tp;
    if tc == 'G' {
        if fp == 'C' {
            let m = mc * DG;
            tp = mc - m;
            println!("Descuento 15%: {}", m);
        } else {
            let m = mc * RG;
            tp = mc + m;
            println!("Recargo 10%: {}", m);
        }
    } else if fp == 'C' {
        let m = mc * DA;
        tp = mc - m;
        println!("Descuento 20%: {}", m);
    } else {
        let m = mc * RA;
        tp = mc + m;
        println!("Recargo 5%: {}", m);
    }
    println!("Total a pagar: {}", tp);
}
