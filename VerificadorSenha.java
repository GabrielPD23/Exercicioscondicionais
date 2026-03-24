//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class VerificadorSenha {
    public static void main(String[] args) {
        // Criamos o scanner para ler a entrada do teclado
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite a senha: ");
        String senhaFornecida = leitor.nextLine();

        // Verificamos a validade usando o método .equals()
        if (senhaFornecida.equals("R10p5")) {
            System.out.println("acesso concedido");
        } else {
            System.out.println("acesso negado");
        }

        // Fechamos o leitor
        leitor.close();
    }
}