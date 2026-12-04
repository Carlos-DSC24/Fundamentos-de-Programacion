use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Empresa (1/2/3): ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let e: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Producto (101/102/103): ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let p: i32 = entrada.trim().parse().unwrap();

    let c = match (e, p) {
        (1, 101) => "EXCELENTE", (1, 102) => "BUENA", (1, 103) => "REGULAR",
        (2, 101) => "BUENA", (2, 102) => "REGULAR", (2, 103) => "MALA",
        (3, 101) => "REGULAR", (3, 102) => "MALA", (3, 103) => "PESIMA",
        _ => "",
    };
    println!("Calidad: {}", c);
}
