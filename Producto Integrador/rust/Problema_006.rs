use std::io::{self, Write};
fn read_i32(p: &str) -> i32 {
    print!("{}", p); io::stdout().flush().unwrap();
    let mut s = String::new(); io::stdin().read_line(&mut s).unwrap();
    s.trim().parse().unwrap_or(0)
}
fn main() {
    let mut n = read_i32("Numero de 5 digitos: ");
    let mut ni = 0;
    for _ in 0..4 {
        ni = ni * 10 + (n % 10);
        n /= 10;
    }
    ni = ni * 10 + n;
    println!("Inverso: {}", ni);
}
