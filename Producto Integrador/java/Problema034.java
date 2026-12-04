import java.util.Scanner;

public class Problema034 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Puntaje: ");
        int p = sc.nextInt();
        String c;
        if (p <= 39) c = "Sin premio";
        else if (p <= 69) c = "Un polo";
        else if (p <= 89) c = "Una gorra";
        else c = "Una mochila";
        System.out.println("Premio: " + c);
    }
}
