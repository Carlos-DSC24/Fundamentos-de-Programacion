use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero 1: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n1: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Numero 2: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n2: i32 = entrada.trim().parse().unwrap();

    while n2 != 0 {
        let r = n1 % n2;
        n1 = n2;
        n2 = r;
    }
    println!("MCD: {}", n1);
}
