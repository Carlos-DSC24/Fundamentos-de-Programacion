use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let mut s = 0;
    let mut i = 1;
    while i <= n {
        s += i;
        i += 1;
    }
    println!("Suma: {}", s);
}
