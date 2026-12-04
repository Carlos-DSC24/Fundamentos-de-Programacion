use std::io::{self, Write};
fn read_f64(p: &str) -> f64 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0.0)
}
fn main() {
    let r = read_f64("Radio: ");
    println!("Area: {:.4}", 3.14159 * r.powi(2));
}
