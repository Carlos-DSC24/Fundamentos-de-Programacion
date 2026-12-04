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

    let s1: i32 = (1..=(n1 / 2)).filter(|&i| n1 % i == 0).sum();
    let s2: i32 = (1..=(n2 / 2)).filter(|&i| n2 % i == 0).sum();
    let r = if n1 == s2 && n2 == s1 { "SON AMIGOS" } else { "NO SON AMIGOS" };
    println!("Resultado: {}", r);
}
