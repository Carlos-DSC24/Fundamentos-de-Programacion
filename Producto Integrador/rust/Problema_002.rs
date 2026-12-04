use std::io::{self, Write};
fn read_i32(p: &str) -> i32 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0)
}
fn main() {
    let n1 = read_i32("Numero 1: ");
    let n2 = read_i32("Numero 2: ");
    println!("Cociente: {}", n1 / n2);
    println!("Residuo: {}", n1 % n2);
}
