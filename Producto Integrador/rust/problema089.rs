use std::io::{self, Write};

fn main() {
    let mut a = [[0; 2]; 2];
    let mut b = [[0; 2]; 2];
    let mut p = [[0; 2]; 2];
    for f in 0..2 {
        for c in 0..2 {
            let mut entrada = String::new();
            print!("A[{},{}]: ", f, c);
            io::stdout().flush().unwrap();
            io::stdin().read_line(&mut entrada).unwrap();
            a[f][c] = entrada.trim().parse().unwrap();
        }
    }
    for f in 0..2 {
        for c in 0..2 {
            let mut entrada = String::new();
            print!("B[{},{}]: ", f, c);
            io::stdout().flush().unwrap();
            io::stdin().read_line(&mut entrada).unwrap();
            b[f][c] = entrada.trim().parse().unwrap();
        }
    }
    for f in 0..2 {
        for c in 0..2 {
            for k in 0..2 { p[f][c] += a[f][k] * b[k][c]; }
        }
    }
    println!("Matriz producto:");
    for f in 0..2 {
        println!("{} {}", p[f][0], p[f][1]);
    }
}
