import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) throws Exception {

        Scanner sc = new Scanner(System.in);

        int num1, num2;
        char operador;

        System.out.print("Digite o primeiro número: ");
        num1 = sc.nextInt();
        System.out.print("Digite o operador matemático (+, -, *, /): ");
        operador = sc.next().charAt(0);
        System.out.print("Digite o segundo número: ");
        num2 = sc.nextInt();

        if (operador == '+') {
            System.out.println("Seu resultado: " + (num1 + num2));

        } else if (operador == '-') {
            System.out.println("Seu resultado: " + (num1 - num2));

        } else if (operador == '*') {
            System.out.println("Seu resultado: " + (num1 * num2));
            
        } else if (operador == '/') {
            System.out.println("Seu resultado: " + (num1 / num2));
            
        } else {
            System.out.println("Operador inválido");
        }

        sc.close();
    }
}