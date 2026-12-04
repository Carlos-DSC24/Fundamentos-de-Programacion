use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Dia: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let d: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Mes: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let m: i32 = entrada.trim().parse().unwrap();

    let e = match m {
        1 | 2 | 3 => if m == 3 && d > 20 { "OTONO" } else { "VERANO" },
        4 | 5 | 6 => if m == 6 && d > 21 { "INVIERNO" } else { "OTONO" },
        7 | 8 | 9 => if m == 9 && d > 22 { "PRIMAVERA" } else { "INVIERNO" },
        10 | 11 | 12 => if m == 12 && d > 20 { "VERANO" } else { "PRIMAVERA" },
        _ => "",
    };
    println!("Estacion: {}", e);
}
