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

    let mut cp = 0;
    let mut cn = 0;
    let mut i = ni;
    while i <= nf {
        if i > 0 { cp += 1; }
        else if i < 0 { cn += 1; }
        i += 1;
    }
    println!("Cantidad positivos: {}", cp);
    println!("Cantidad negativos: {}", cn);
}
