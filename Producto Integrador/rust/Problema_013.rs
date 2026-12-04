use std::io::{self, Write};
fn main() {
    print!("Caracter: "); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    let c = s.trim().chars().next().unwrap_or(' ').to_ascii_lowercase();
    let r = if matches!(c, 'a' | 'e' | 'i' | 'o' | 'u') { "ES VOCAL" } else { "NO ES VOCAL" };
    println!("Resultado: {}", r);
}
