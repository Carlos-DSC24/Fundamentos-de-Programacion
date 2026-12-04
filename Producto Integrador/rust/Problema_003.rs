use std::io::{self, Write};
fn read_f64(p: &str) -> f64 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0.0)
}
fn main() {
    let vv = read_f64("Valor de venta: ");
    let igv = vv * 0.19;
    let pv = vv + igv;
    println!("IGV: {:.2}", igv);
    println!("Precio de venta: {:.2}", pv);
}
