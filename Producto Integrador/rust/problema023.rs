use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("a: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let a: f64 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("b: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let b: f64 = entrada.trim().parse().unwrap();

    let x = if a != 0.0 { -b / a } else { 0.0 };
    println!("x: {}", x);
}
