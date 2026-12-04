use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n: i32 = entrada.trim().parse().unwrap();

    let mut c = 0;
    loop {
        n /= 10;
        c += 1;
        if n == 0 { break; }
    }
    println!("Cantidad de cifras: {}", c);
}
