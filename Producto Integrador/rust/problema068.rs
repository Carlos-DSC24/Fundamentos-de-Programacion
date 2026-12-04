use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Cantidad de terminos: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let (mut a, mut b, mut s) = (0, 1, 0);
    for _ in 0..n {
        s += a;
        let c = a + b;
        a = b;
        b = c;
    }
    println!("Suma Fibonacci: {}", s);
}
