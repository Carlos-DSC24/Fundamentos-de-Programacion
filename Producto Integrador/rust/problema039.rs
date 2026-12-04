use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Dia: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut d: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Mes: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut m: i32 = entrada.trim().parse().unwrap();

    entrada.clear();
    print!("Ano: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut a: i32 = entrada.trim().parse().unwrap();

    let dmax = match m {
        1 | 3 | 5 | 7 | 8 | 10 | 12 => 31,
        4 | 6 | 9 | 11 => 30,
        2 => if (a % 4 == 0) && (a % 100 != 0 || a % 400 == 0) { 29 } else { 28 },
        _ => 30,
    };
    d += 1;
    if d > dmax {
        d = 1;
        m += 1;
        if m == 13 {
            m = 1;
            a += 1;
        }
    }
    println!("Dia: {}", d);
    println!("Mes: {}", m);
    println!("Ano: {}", a);
}
