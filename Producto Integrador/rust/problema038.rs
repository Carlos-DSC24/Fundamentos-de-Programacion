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

    entrada.clear();
    print!("Ano: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let a: i32 = entrada.trim().parse().unwrap();

    let ml = match m {
        1 => "Enero", 2 => "Febrero", 3 => "Marzo",
        4 => "Abril", 5 => "Mayo", 6 => "Junio",
        7 => "Julio", 8 => "Agosto", 9 => "Septiembre",
        10 => "Octubre", 11 => "Noviembre", 12 => "Diciembre",
        _ => "",
    };
    println!("{} de {} de {}", d, ml, a);
}
