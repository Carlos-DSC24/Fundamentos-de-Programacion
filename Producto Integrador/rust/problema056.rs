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
    let n2: i32 = entrada.trim().parse().unwrap();

    let mut c = 0;
    while n1 >= n2 {
        n1 -= n2;
        c += 1;
    }
    println!("Cociente: {}", c);
    println!("Residuo: {}", n1);
}
