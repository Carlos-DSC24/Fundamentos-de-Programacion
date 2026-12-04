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
    for i in 0..4 {
        for j in 0..(4 - i) {
            if a[j] > a[j + 1] {
                a.swap(j, j + 1);
            }
        }
    }
    println!("Arreglo ordenado:");
    for x in a { println!("{}", x); }
}
