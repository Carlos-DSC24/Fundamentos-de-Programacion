use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Temperatura: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let t: i32 = entrada.trim().parse().unwrap();

    let c = if t < 10 {
        "FRIO"
    } else if t <= 20 {
        "NUBLADO"
    } else if t <= 30 {
        "CALOR"
    } else {
        "TROPICAL"
    };
    println!("Clima: {}", c);
}
