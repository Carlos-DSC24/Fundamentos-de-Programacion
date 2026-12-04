use std::io::{self, Write};
fn read_f64(p: &str) -> f64 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0.0)
}
fn main() {
    let a = read_f64("Numero (a): ");
    let n = read_f64("Indice (n): ");
    println!("Raiz: {:.4}", a.powf(1.0 / n));
}
