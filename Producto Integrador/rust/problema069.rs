use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Terminos: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: u64 = entrada.trim().parse().unwrap();

    let mut e = 1.0_f64;
    let mut f: u64 = 1;
    for i in 1..=n {
        f *= i;
        e += 1.0 / (f as f64);
    }
    println!("Valor de e: {}", e);
}
