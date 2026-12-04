use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Mes: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let m: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Ano: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let a: i32 = entrada.trim().parse().unwrap();

    let feb = if (a % 4 == 0) && (a % 100 != 0 || a % 400 == 0) { 29 } else { 28 };
    let (d, ml) = match m {
        1 => (31, "Enero"), 2 => (feb, "Febrero"), 3 => (31, "Marzo"),
        4 => (30, "Abril"), 5 => (31, "Mayo"), 6 => (30, "Junio"),
        7 => (31, "Julio"), 8 => (31, "Agosto"), 9 => (30, "Septiembre"),
        10 => (31, "Octubre"), 11 => (30, "Noviembre"), 12 => (31, "Diciembre"),
        _ => (0, ""),
    };
    println!("Mes: {}", ml);
    println!("Dias: {}", d);
}
