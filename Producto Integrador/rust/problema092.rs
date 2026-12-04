use std::io::{self, Write};

fn main() {
    let mut cad = String::new();
    print!("Cadena: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut cad).unwrap();
    let v = cad.to_lowercase().chars().filter(|c| "aeiou".contains(*c)).count();
    println!("Vocales: {}", v);
}
