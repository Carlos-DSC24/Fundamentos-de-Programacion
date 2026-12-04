use std::io::{self, Write};
fn read_f64(p: &str) -> f64 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0.0)
}
fn main() {
    let c = read_f64("Consumo: ");
    let d = if c <= 100.0 { c * 0.10 } else if c <= 200.0 { c * 0.20 } else { c * 0.30 };
    let i = (c - d) * 0.19;
    let p = c - d + i;
    println!("Descuento: {:.2}
Impuesto: {:.2}
Importe a pagar: {:.2}", d, i, p);
}
