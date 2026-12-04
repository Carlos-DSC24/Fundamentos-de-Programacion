use std::io::{self, Write};

fn main() {
    let mut cad = String::new();
    print!("Cadena: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut cad).unwrap();
    let cad = cad.trim_end();
    println!("Longitud: {}", cad.chars().count());
}
