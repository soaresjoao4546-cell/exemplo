import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Primeiro número: ");
        double a = sc.nextDouble();

        System.out.print("Operação (+, -, *, /): ");
        char op = sc.next().charAt(0);

        System.out.print("Segundo número: ");
        double b = sc.nextDouble();

        double resultado = 0;

        switch (op) {
            case '+': resultado = a + b; break;
            case '-': resultado = a - b; break;
            case '*': resultado = a * b; break;
            case '/': resultado = a / b; break;
            default: System.out.println("Operação inválida"); return;
        }

        System.out.println("Resultado: " + resultado);
        System.out.println("exemplo de inclusão";)
    }
}