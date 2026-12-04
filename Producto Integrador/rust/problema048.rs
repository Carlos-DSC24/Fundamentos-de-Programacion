use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero base 10: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Base destino: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let b: i32 = entrada.trim().parse().unwrap();

    let mut nb = 0;
    let mut p = 1;
    while n > 0 {
        let d = n % b;
        nb += d * p;
        p *= 10;
        n /= b;
    }
    println!("Numero convertido: {}", nb);
}
