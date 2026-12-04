use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero inicial: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let ni: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Numero final: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let nf: i32 = entrada.trim().parse().unwrap();

    let mut c = 0;
    let mut i = ni;
    while i <= nf {
        if i % 5 == 0 { c += 1; }
        i += 1;
    }
    println!("Cantidad: {}", c);
}
