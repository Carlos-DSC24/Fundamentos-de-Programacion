use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Terminos: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let mut pi = 0.0_f64;
    let mut sig = 1.0_f64;
    for i in 1..=n {
        pi += sig * (4.0 / ((2 * i - 1) as f64));
        sig *= -1.0;
    }
    println!("Valor de PI: {}", pi);
}
