use std::io::{self, Write};

fn main() {
    let mut m = [[0; 2]; 2];
    let mut s = 0;
    for f in 0..2 {
        for c in 0..2 {
            let mut entrada = String::new();
            print!("Elemento [{},{}]: ", f, c);
            io::stdout().flush().unwrap();
            io::stdin().read_line(&mut entrada).unwrap();
            m[f][c] = entrada.trim().parse().unwrap();
            s += m[f][c];
        }
    }
    println!("Suma matriz: {}", s);
}
