use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Canal: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let c: i32 = entrada.trim().parse().unwrap();

    let n = match c {
        2 => "FRECUENCIA LATINA",
        4 => "AMERICA TELEVISION",
        5 => "PANAMERICANA TELEVISION",
        7 => "TV PERU",
        9 => "ANDINA DE TELEVISION",
        11 => "RED GLOBAL",
        13 => "URANIO 15",
        _ => "NO ES UN CANAL VALIDO",
    };
    println!("Nombre: {}", n);
}
