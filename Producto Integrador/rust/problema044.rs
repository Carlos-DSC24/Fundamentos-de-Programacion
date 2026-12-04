use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n: i32 = entrada.trim().parse().unwrap();

    let mut c = 0;
    while n > 0 {
        let d = n % 10;
        if d % 2 == 0 { c += 1; }
        n /= 10;
    }
    println!("Cantidad digitos pares: {}", c);
}
