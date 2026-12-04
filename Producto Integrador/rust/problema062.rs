use std::io::{self, Write};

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

    let mut p: i64 = 1;
    for _ in 0..e { p *= b; }
    println!("Potencia: {}", p);
}
