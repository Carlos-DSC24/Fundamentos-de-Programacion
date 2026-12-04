use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero 1: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n1: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Numero 2: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n2: i32 = entrada.trim().parse().unwrap();

    let (mut a, mut b) = (n1, n2);
    while b != 0 {
        let r = a % b;
        a = b;
        b = r;
    }
    let mcm = (n1 * n2) / a;
    println!("MCM: {}", mcm);
}
