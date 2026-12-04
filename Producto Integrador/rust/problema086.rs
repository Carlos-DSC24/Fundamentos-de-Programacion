use std::io::{self, Write};

fn main() {
    let mut m = [[0; 3]; 2];
    let mut t = [[0; 2]; 3];
    for f in 0..2 {
        for c in 0..3 {
            let mut entrada = String::new();
            print!("M[{},{}]: ", f, c);
            io::stdout().flush().unwrap();
            io::stdin().read_line(&mut entrada).unwrap();
            m[f][c] = entrada.trim().parse().unwrap();
            t[c][f] = m[f][c];
        }
    }
    println!("Matriz transpuesta:");
    for f in 0..3 {
        println!("{} {}", t[f][0], t[f][1]);
    }
}
