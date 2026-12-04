use std::io::{self, Write};

fn main() {
    let mut a = [0; 5];
    let (mut cp, mut ci) = (0, 0);
    for i in 0..5 {
        let mut entrada = String::new();
        print!("Numero {}: ", i + 1);
        io::stdout().flush().unwrap();
        io::stdin().read_line(&mut entrada).unwrap();
        a[i] = entrada.trim().parse().unwrap();
        if a[i] % 2 == 0 { cp += 1; } else { ci += 1; }
    }
    println!("Pares: {}", cp);
    println!("Impares: {}", ci);
}
