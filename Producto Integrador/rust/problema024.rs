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

    entrada.clear();
    print!("c: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let c: f64 = entrada.trim().parse().unwrap();

    let d = (b * b) - 4.0 * a * c;
    let (x1, x2) = if a != 0.0 && d >= 0.0 {
        ((-b + d.sqrt()) / (2.0 * a), (-b - d.sqrt()) / (2.0 * a))
    } else {
        (0.0, 0.0)
    };
    println!("x1: {}", x1);
    println!("x2: {}", x2);
}
