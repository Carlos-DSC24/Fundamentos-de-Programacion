use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let d = match n {
        1 => "DOMINGO",
        2 => "LUNES",
        3 => "MARTES",
        4 => "MIERCOLES",
        5 => "JUEVES",
        6 => "VIERNES",
        7 => "SABADO",
        _ => "",
    };
    println!("Dia: {}", d);
}
