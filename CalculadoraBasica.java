//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class CalculadoraBasica {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o primeiro número: ");
        double n1 = leitor.nextDouble();

        System.out.print("Digite a operação (+, -, *, /): ");
        // Lendo a operação como char
        char operacao = leitor.next().charAt(0);

        System.out.print("Digite o segundo número: ");
        double n2 = leitor.nextDouble();

        double resultado = 0;
        boolean operacaoValida = true;

        // Verificação da operação
        switch (operacao) {
            case '+':
                resultado = n1 + n2;
                break;
            case '-':
                resultado = n1 - n2;
                break;
            case '*':
                resultado = n1 * n2;
                break;
            case '/':
                // Restrição: verificar se o divisor é maior que zero
                if (n2 <= 0) {
                    System.out.println("Impossível dividir!!");
                    operacaoValida = false;
                } else {
                    resultado = n1 / n2;
                }
                break;
            default:
                // Restrição: sinal que não corresponde a uma operação
                System.out.println("Sinal Inválido");
                operacaoValida = false;
        }

        // Se a operação foi válida, imprime o resultado
        if (operacaoValida) {
            System.out.println("Resultado: " + resultado);
        }

        leitor.close();
    }
}