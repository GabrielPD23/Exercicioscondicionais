//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class CalculoINSS {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite o salário da pessoa: R$ ");
        double salario = leitor.nextDouble();
        double desconto = 0;

        // Estrutura de decisão baseada na tabela
        if (salario <= 600.00) {
            desconto = 0; // Isento
        } else if (salario <= 1200.00) {
            desconto = salario * 0.20; // 20%
        } else if (salario <= 2000.00) {
            desconto = salario * 0.25; // 25%
        } else {
            desconto = salario * 0.30; // 30% para acima de 2000
        }

        // Saída dos resultados
        if (desconto == 0) {
            System.out.println("A pessoa está isenta de desconto do INSS.");
        } else {
            System.out.printf("O valor do desconto do INSS é: R$ %.2f%n", desconto);
            System.out.printf("Salário líquido: R$ %.2f%n", (salario - desconto));
        }

        leitor.close();
    }
}