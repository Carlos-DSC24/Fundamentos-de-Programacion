use std::io::{self, Write};

fn main() {
    let mut a = [0; 5];
    for i in 0..5 {
        let mut entrada = String::new();
        print!("Numero {}: ", i + 1);
        io::stdout().flush().unwrap();
        io::stdin().read_line(&mut entrada).unwrap();
        a[i] = entrada.trim().parse().unwrap();
    }
    let m = a.iter().min().unwrap();
    println!("Menor: {}", m);
}
