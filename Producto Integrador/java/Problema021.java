import java.util.Scanner;

public class Problema021 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Temperatura: ");
        int t = sc.nextInt();
        String c;
        if (t < 10) c = "FRIO";
        else if (t <= 20) c = "NUBLADO";
        else if (t <= 30) c = "CALOR";
        else c = "TROPICAL";
        System.out.println("Clima: " + c);
    }
}
