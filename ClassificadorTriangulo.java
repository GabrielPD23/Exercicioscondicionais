//Gabriel Pinheiro Damião RA: 12525210743
import java.util.Scanner;

public class ClassificadorTriangulo {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        // Entrada dos três lados
        System.out.print("Digite o lado A: ");
        int ladoA = leitor.nextInt();

        System.out.print("Digite o lado B: ");
        int ladoB = leitor.nextInt();

        System.out.print("Digite o lado C: ");
        int ladoC = leitor.nextInt();

        // Lógica de classificação
        if (ladoA == ladoB && ladoB == ladoC) {
            // Todos os lados iguais
            System.out.println("Triângulo Equilátero");
        } else if (ladoA == ladoB || ladoA == ladoC || ladoB == ladoC) {
            // Pelo menos dois lados iguais
            System.out.println("Triângulo Isósceles");
        } else {
            // Todos os lados diferentes
            System.out.println("Triângulo Escaleno");
        }

        leitor.close();
    }
}