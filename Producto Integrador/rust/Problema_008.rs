use std::io::{self, Write};
fn read_f64(p: &str) -> f64 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0.0)
}
fn main() {
    let c = read_f64("Capital: ");
    let r = read_f64("Tasa de interes (%): ");
    let t = read_f64("Tiempo: ");
    let m = (1.0 + r / 100.0).powf(t) * c;
    println!("Interes: {:.2}", m - c);
    println!("Monto: {:.2}", m);
}
