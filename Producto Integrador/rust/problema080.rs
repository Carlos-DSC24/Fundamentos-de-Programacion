use std::io::{self, Write};

fn main() {
    let mut a = [0; 5];
    let mut c = 0;
    for i in 0..5 {
        let mut entrada = String::new();
        print!("Numero {}: ", i + 1);
        io::stdout().flush().unwrap();
        io::stdin().read_line(&mut entrada).unwrap();
        a[i] = entrada.trim().parse().unwrap();
        if a[i] > 0 { c += 1; }
    }
    let p = ((c as f64) * 100.0) / 5.0;
    println!("Porcentaje positivos: {}%", p);
}
