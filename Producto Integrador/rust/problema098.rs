use std::io::{self, Write};

fn factorial_rec(n: u64) -> u64 {
    if n <= 1 { 1 } else { n * factorial_rec(n - 1) }
}

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: u64 = entrada.trim().parse().unwrap();

    println!("Factorial: {}", factorial_rec(n));
}
