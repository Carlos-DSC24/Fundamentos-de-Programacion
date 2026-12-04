use std::io::{self, Write};

fn fibonacci_rec(n: u32) -> u32 {
    if n <= 1 { n } else { fibonacci_rec(n - 1) + fibonacci_rec(n - 2) }
}

fn main() {
    let mut entrada = String::new();
    print!("Posicion: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: u32 = entrada.trim().parse().unwrap();

    println!("Fibonacci: {}", fibonacci_rec(n));
}
