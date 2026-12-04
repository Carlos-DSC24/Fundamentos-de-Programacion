import java.util.Scanner;

public class Problema027 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Operador: ");
        char op = sc.next().charAt(0);
        System.out.print("Numero 1: ");
        int n1 = sc.nextInt();
        System.out.print("Numero 2: ");
        int n2 = sc.nextInt();
        int r = switch (op) {
            case '+' -> n1 + n2;
            case '-' -> n1 - n2;
            case '*' -> n1 * n2;
            case '/' -> (n2 != 0) ? n1 / n2 : 0;
            default -> 0;
        };
        System.out.println("Resultado: " + r);
    }
}
