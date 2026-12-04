use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let s: i32 = (1..=(n / 2)).filter(|&i| n % i == 0).sum();
    let r = if n == s && n > 0 { "ES PERFECTO" } else { "NO ES PERFECTO" };
    println!("Resultado: {}", r);
}
