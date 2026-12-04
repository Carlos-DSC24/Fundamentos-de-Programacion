use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Dado 1: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let d1: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Dado 2: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let d2: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Dado 3: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let d3: i32 = entrada.trim().parse().unwrap();

    let seises = [d1, d2, d3].iter().filter(|&&x| x == 6).count();
    let r = match seises {
        3 => "ORO",
        2 => "PLATA",
        1 => "BRONCE",
        _ => "PERDIO",
    };
    println!("Resultado: {}", r);
}
