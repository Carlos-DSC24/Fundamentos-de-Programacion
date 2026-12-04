use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let mut flag = n > 1;
    for i in 2..=(n / 2) {
        if n % i == 0 {
            flag = false;
            break;
        }
    }
    let r = if flag { "ES PRIMO" } else { "NO ES PRIMO" };
    println!("Resultado: {}", r);
}
