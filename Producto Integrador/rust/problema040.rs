use std::io::{self, Write};

fn main() {
    let mut entrada = String::new();
    print!("Numero: ");
    io::stdout().flush().unwrap();
    io::stdin().read_line(&mut entrada).unwrap();
    let n: usize = entrada.trim().parse().unwrap();

    let miles = ["", "M", "MM", "MMM"];
    let centenas = ["", "C", "CC", "CCC", "CD", "D", "DC", "DCC", "DCCC", "CM"];
    let decenas = ["", "X", "XX", "XXX", "XL", "L", "LX", "LXX", "LXXX", "XC"];
    let unidades = ["", "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX"];

    let r = format!(
        "{}{}{}{}",
        miles[n / 1000],
        centenas[(n % 1000) / 100],
        decenas[(n % 100) / 10],
        unidades[n % 10]
    );
    println!("Romano: {}", r);
}
