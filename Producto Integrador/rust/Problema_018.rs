use std::io::{self, Write};
fn read_i32(p: &str) -> i32 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0)
}
fn main() {
    let mut v = [read_i32("Numero 1: "), read_i32("Numero 2: "), read_i32("Numero 3: ")];
    v.sort();
    println!("Orden ascendente: {}, {}, {}", v[0], v[1], v[2]);
}
