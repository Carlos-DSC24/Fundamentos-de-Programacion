use std::io::{self, Write};
fn read_i32(p: &str) -> i32 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0)
}
fn main() {
    let mut t = read_i32("Tiempo en segundos: ");
    let h = t / 3600;
    t %= 3600;
    let m = t / 60;
    let s = t % 60;
    println!("Horas: {}
Minutos: {}
Segundos: {}", h, m, s);
}
