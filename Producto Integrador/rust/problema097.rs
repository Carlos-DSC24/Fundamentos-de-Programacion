use std::io::{self, Write};

fn mayor_de_dos(a: i32, b: i32) -> i32 {
    if a > b { a } else { b }
}

fn main() {
    let mut entrada = String::new();
    print!("Numero 1: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n1: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Numero 2: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n2: i32 = entrada.trim().parse().unwrap();

    println!("Mayor: {}", mayor_de_dos(n1, n2));
}
