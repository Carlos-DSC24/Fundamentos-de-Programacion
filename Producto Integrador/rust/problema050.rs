use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Base origen: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let b: i32 = entrada.trim().parse().unwrap();

    let mut n10 = 0;
    let mut p = 1;
    while n > 0 {
        let d = n % 10;
        n10 += d * p;
        p *= b;
        n /= 10;
    }
    println!("Numero base 10: {}", n10);
}
