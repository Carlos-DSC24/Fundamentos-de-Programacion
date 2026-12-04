use std::io::{self, Write};
fn read_i32(p: &str) -> i32 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0)
}
fn main() {
    let n = read_i32("Numero: ");
    let r = if n > 0 { "POSITIVO" } else if n < 0 { "NEGATIVO" } else { "NEUTRO" };
    println!("Resultado: {}", r);
}
