use std::io::{self, Write};

fn main() {
    let mut cad = String::new();
    print!("Cadena: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut cad).unwrap();
    let inv: String = cad.trim_end().chars().rev().collect();
    println!("Invertida: {}", inv);
}
