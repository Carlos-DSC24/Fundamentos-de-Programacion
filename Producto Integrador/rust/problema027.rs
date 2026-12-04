use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Operador: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let op = entrada.trim().chars().next().unwrap();

    entrada.clear();
    print!("Numero 1: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n1: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Numero 2: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n2: i32 = entrada.trim().parse().unwrap();

    let r = match op {
        '+' => n1 + n2,
        '-' => n1 - n2,
        '*' => n1 * n2,
        '/' => if n2 != 0 { n1 / n2 } else { 0 },
        _ => 0,
    };
    println!("Resultado: {}", r);
}
