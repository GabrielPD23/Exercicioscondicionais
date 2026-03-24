//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class VerificaIntervalo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Solicita o número ao usuário
        System.out.print("Digite um número inteiro: ");
        int numero = leitor.nextInt();

        // Verifica se o número está entre 50 e 100 (inclusive)
        if (numero >= 50 && numero <= 100) {
            System.out.println("Pertence ao intervalo");
        } else {
            System.out.println("Não pertence ao intervalo");
        }

        leitor.close();
    }
}