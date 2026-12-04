use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let mut t = n;
    let mut ni = 0;
    while t > 0 {
        let d = t % 10;
        ni = (ni * 10) + d;
        t /= 10;
    }
    let r = if n == ni { "ES CAPICUA" } else { "NO ES CAPICUA" };
    println!("Resultado: {}", r);
}
