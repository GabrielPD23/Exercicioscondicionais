//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class VerificadorVotacao {

    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.println("--- Verificador de Aptidão Eleitoral ---");
        System.out.print("Digite a sua idade: ");
        int idade = leitor.nextInt();

        // Lógica de verificação
        if (idade < 16) {
            System.out.println("Você ainda não tem idade mínima para votar.");
        } 
        else if ((idade >= 16 && idade < 18) || (idade > 70)) {
            System.out.println("Você está apto a votar, mas seu voto é FACULTATIVO.");
        } 
        else {
            System.out.println("Você está apto a votar e seu voto é OBRIGATÓRIO.");
        }

        leitor.close();
    }
}