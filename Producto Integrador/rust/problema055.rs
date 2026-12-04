use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: u64 = entrada.trim().parse().unwrap();

    let mut f: u64 = 1;
    for i in 1..=n { f *= i; }
    println!("Factorial: {}", f);
}
