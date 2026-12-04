use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Hora: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut h: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Minuto: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut m: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Segundo: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut s: i32 = entrada.trim().parse().unwrap();

    s += 1;
    if s == 60 {
        s = 0;
        m += 1;
        if m == 60 {
            m = 0;
            h += 1;
            if h == 24 {
                h = 0;
            }
        }
    }
    println!("Hora: {}", h);
    println!("Minuto: {}", m);
    println!("Segundo: {}", s);
}
