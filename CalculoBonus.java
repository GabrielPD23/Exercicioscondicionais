//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class CalculoBonus {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Digite o salário do funcionário: ");
        double salario = leitor.nextDouble();

        System.out.print("Digite o tempo de empresa (em anos): ");
        int anos = leitor.nextInt();

        double bonus;

        // Lógica: 20% para 5 anos ou mais, 10% para o restante
        if (anos >= 5) {
            bonus = salario * 0.20; // 20% do salário
        } else {
            bonus = salario * 0.10; // 10% do salário
        }

        // Saída do resultado
        System.out.printf("O valor do bônus é: R$ %.2f\n", bonus);

        leitor.close();
    }
}