//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class OrdemDecrescente {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // 1. Leitura dos números
        System.out.print("Digite o primeiro número: ");
        double n1 = leitor.nextDouble();

        System.out.print("Digite o segundo número: ");
        double n2 = leitor.nextDouble();

        // 2. Lógica para verificar qual é o maior e exibir
        System.out.println("--- Ordem Decrescente ---");
        if (n1 > n2) {
            System.out.println(n1 + " , " + n2);
        } else {
            System.out.println(n2 + " , " + n1);
        }

        leitor.close();
    }
}