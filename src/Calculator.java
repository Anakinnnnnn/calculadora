import java.util.Scanner;

public class Calculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Digite o primeiro número: ");
        double num1 = scanner.nextDouble();

        System.out.println("Digite o Segundo numero: ");
        double num2 = scanner.nextDouble();

        System.out.println("Digite a operaçao (+, -, *, /): ");
        char operator = scanner.next().charAt(0);
        scanner.close();
        double result;

        switch(operator) {
            case '+':
                result = num1 + num2;
                break;
            case '-':
                result = num1 - num2;
                break;
            case '*':
                result = num1 * num2;
                break;
            case '/':
                result = num1 / num2;
                break;
            default:
                System.out.println("Operaçao inválida.");
                return;
        }

        System.out.println(num1+" "+operator+" "+num2+": "+result);
    }

}
