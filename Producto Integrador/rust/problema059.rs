use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let mut c = 0;
    for i in 2..=n {
        let mut flag = true;
        for j in 2..=(i / 2) {
            if i % j == 0 {
                flag = false;
                break;
            }
        }
        if flag { c += 1; }
    }
    println!("Cantidad de primos: {}", c);
}
