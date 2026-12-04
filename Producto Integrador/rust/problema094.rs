use std::io::{self, Write};

fn main() {
    let mut cad = String::new();
    print!("Palabra: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut cad).unwrap();
    let cad = cad.trim().to_lowercase();
    let inv: String = cad.chars().rev().collect();
    println!("{}", if cad == inv { "ES PALINDROMO" } else { "NO ES PALINDROMO" });
}
