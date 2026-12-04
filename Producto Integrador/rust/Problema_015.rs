use std::io::{self, Write};
fn read_i32(p: &str) -> i32 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0)
}
fn main() {
    let n = read_i32("Numero: ");
    println!("Resultado: {}", if n % 2 == 0 { "PAR" } else { "IMPAR" });
}
