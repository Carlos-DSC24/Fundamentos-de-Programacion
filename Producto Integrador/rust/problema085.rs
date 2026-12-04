use std::io::{self, Write};

fn main() {
    let mut a = [[0; 2]; 2];
    let mut b = [[0; 2]; 2];
    let mut s = [[0; 2]; 2];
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
            s[f][c] = a[f][c] + b[f][c];
        }
    }
    println!("Matriz suma:");
    for f in 0..2 {
        println!("{} {}", s[f][0], s[f][1]);
    }
}
