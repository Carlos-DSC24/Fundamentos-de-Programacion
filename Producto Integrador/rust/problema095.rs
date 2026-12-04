use std::io::{self, Write};

fn main() {
    let mut cad = String::new();
    print!("Cadena: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut cad).unwrap();
    println!("Mayusculas: {}", cad.trim_end().to_uppercase());
}
