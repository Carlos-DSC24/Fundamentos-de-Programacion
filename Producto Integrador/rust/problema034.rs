use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Puntaje: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let p: i32 = entrada.trim().parse().unwrap();

    let c = match p {
        0..=39 => "Sin premio",
        40..=69 => "Un polo",
        70..=89 => "Una gorra",
        _ => "Una mochila",
    };
    println!("Premio: {}", c);
}
