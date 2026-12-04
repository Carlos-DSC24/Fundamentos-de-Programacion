use std::io::{self, Write};

fn main() {
    let mut m = [[0; 3]; 3];
    for f in 0..3 {
        for c in 0..3 {
            let mut entrada = String::new();
            print!("Elemento [{},{}]: ", f, c);
            io::stdout().flush().unwrap();
            io::stdin().read_line(&mut entrada).unwrap();
            m[f][c] = entrada.trim().parse().unwrap();
        }
    }
    let s: i32 = (0..3).map(|i| m[i][i]).sum();
    println!("Suma diagonal principal: {}", s);
}
