use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Mes: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let m: i32 = entrada.trim().parse().unwrap();

    let e = match m {
        1 | 2 | 3 => "VERANO",
        4 | 5 | 6 => "OTONO",
        7 | 8 | 9 => "INVIERNO",
        10 | 11 | 12 => "PRIMAVERA",
        _ => "",
    };
    println!("Estacion: {}", e);
}
