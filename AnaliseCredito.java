//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class AnaliseCredito {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Entrada de dados
        System.out.print("Informe o salário bruto: ");
        double salarioBruto = leitor.nextDouble();

        System.out.print("Informe o valor da prestação: ");
        double valorPrestacao = leitor.nextDouble();

        // Processamento: Calcula o limite de 30%
        double limiteMaximo = salarioBruto * 0.30;

        // Saída: Verifica se a prestação cabe no bolso
        if (valorPrestacao <= limiteMaximo) {
            System.out.println("Empréstimo pode ser concedido!");
        } else {
            System.out.println("Empréstimo não pode ser concedido!");
        }

        leitor.close();
    }
}