//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class PesoIdeal {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        System.out.print("Digite sua altura (ex: 1.75): ");
        double altura = leitor.nextDouble();

        System.out.print("Digite o sexo (M para masculino / F para feminino): ");
        char sexo = leitor.next().toUpperCase().charAt(0);

        double pesoIdeal = 0;

        if (sexo == 'M') {
            pesoIdeal = (72.7 * altura) - 58;
            System.out.printf("O seu peso ideal é: %.2f kg\n", pesoIdeal);
        } else if (sexo == 'F') {
            pesoIdeal = (62.1 * altura) - 44.7;
            System.out.printf("O seu peso ideal é: %.2f kg\n", pesoIdeal);
        } else {
            System.out.println("Sexo inválido! Use M ou F.");
        }

        leitor.close();
    }
}