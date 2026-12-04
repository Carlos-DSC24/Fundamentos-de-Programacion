use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let mut n: i32 = entrada.trim().parse().unwrap();

    let mut ni = 0;
    while n > 0 {
        let d = n % 10;
        ni = (ni * 10) + d;
        n /= 10;
    }
    println!("Inverso: {}", ni);
}
