use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Colegio (N/P): ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let c = entrada.trim().chars().next().unwrap();

    entrada.clear();
    print!("Nivel (A/B/C): ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n = entrada.trim().chars().next().unwrap();

    let p = match (c, n) {
        ('N', 'A') => 300, ('N', 'B') => 200, ('N', 'C') => 100,
        ('P', 'A') => 400, ('P', 'B') => 300, ('P', 'C') => 200,
        _ => 0,
    };
    println!("Importe a pagar: {}", p);
}
