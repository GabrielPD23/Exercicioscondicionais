//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class MaiorNumero {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Leitura dos três números
        System.out.print("Digite o primeiro número: ");
        int n1 = leitor.nextInt();

        System.out.print("Digite o segundo número: ");
        int n2 = leitor.nextInt();

        System.out.print("Digite o terceiro número: ");
        int n3 = leitor.nextInt();

        // 1. Verifica se todos são iguais
        if (n1 == n2 && n2 == n3) {
            System.out.println("os números são iguais");
        } else {
            // 2. Caso contrário, encontra o maior
            int maior = n1; // Começamos assumindo que o primeiro é o maior

            if (n2 > maior) {
                maior = n2;
            }
            
            if (n3 > maior) {
                maior = n3;
            }

            System.out.println("O maior dos 3 números é: " + maior);
        }

        leitor.close();
    }
}