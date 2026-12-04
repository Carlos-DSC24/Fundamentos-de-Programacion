use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Mes: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let m: i32 = entrada.trim().parse().unwrap();

    let l = match m {
        1 => "ENERO", 2 => "FEBRERO", 3 => "MARZO",
        4 => "ABRIL", 5 => "MAYO", 6 => "JUNIO",
        7 => "JULIO", 8 => "AGOSTO", 9 => "SEPTIEMBRE",
        10 => "OCTUBRE", 11 => "NOVIEMBRE", 12 => "DICIEMBRE",
        _ => "NO ES MES VALIDO",
    };
    println!("Mes en letras: {}", l);
}
