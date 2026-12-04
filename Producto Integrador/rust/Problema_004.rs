use std::io::{self, Write};
fn read_u32(p: &str) -> u32 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0)
}
fn main() {
    let a = read_u32("Base (a): ") as u64;
    let n = read_u32("Exponente (n): ");
    println!("Potencia: {}", a.pow(n));
}
