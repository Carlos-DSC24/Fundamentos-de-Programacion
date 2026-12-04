use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: i32 = entrada.trim().parse().unwrap();

    let r = match n {
        1 => "I", 2 => "II", 3 => "III",
        4 => "IV", 5 => "V", 6 => "VI",
        7 => "VII", 8 => "VIII", 9 => "IX",
        10 => "X",
        _ => "NO VALIDO",
    };
    println!("Romano: {}", r);
}
