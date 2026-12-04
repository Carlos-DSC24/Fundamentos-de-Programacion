use std::io::{self, Write};

fn potencia_rec(b: i64, e: u32) -> i64 {
    if e == 0 { 1 } else { b * potencia_rec(b, e - 1) }
}

fn main() {
    let mut entrada = String::new();
    print!("Base: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let b: i64 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Exponente: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let e: u32 = entrada.trim().parse().unwrap();

    println!("Potencia: {}", potencia_rec(b, e));
}
