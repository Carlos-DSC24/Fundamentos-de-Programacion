use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Base: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let b: i32 = entrada.trim().parse().unwrap();

    let mut r = "SI PERTENECE";
    while n > 0 {
        let d = n % 10;
        if d >= b {
            r = "NO PERTENECE";
            break;
        }
        n /= 10;
    }
    println!("Resultado: {}", r);
}
