use std::io::{self, Write};

fn main() {
    let mut m = [[0; 3]; 3];
    for f in 0..3 {
        for c in 0..3 {
            let mut entrada = String::new();
            print!("M[{},{}]: ", f, c);
            io::stdout().flush().unwrap();
            io::stdin().read_line(&mut entrada).unwrap();
            m[f][c] = entrada.trim().parse().unwrap();
        }
    }
    let mut sim = true;
    for f in 0..3 {
        for c in 0..3 {
            if m[f][c] != m[c][f] { sim = false; }
        }
    }
    println!("{}", if sim { "ES SIMETRICA" } else { "NO ES SIMETRICA" });
}
