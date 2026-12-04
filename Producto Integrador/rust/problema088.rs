use std::io::{self, Write};

fn main() {
    let mut m = [[0; 3]; 2];
    for f in 0..2 {
        for c in 0..3 {
            let mut entrada = String::new();
            print!("M[{},{}]: ", f, c);
            io::stdout().flush().unwrap();
            io::stdin().read_line(&mut entrada).unwrap();
            m[f][c] = entrada.trim().parse().unwrap();
        }
    }
    for c in 0..3 {
        let scol: i32 = (0..2).map(|f| m[f][c]).sum();
        println!("Suma columna {}: {}", c, scol);
    }
}
