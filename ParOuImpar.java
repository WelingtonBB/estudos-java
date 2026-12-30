import java.util.Scanner;

public class ParOuImpar {

    // 1. Método que verifica se o número é par
    public static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.print("Digite um numero: ");
        int numero = entrada.nextInt();

        // 2. Usando o método dentro do if
        if (ehPar(numero)) {
            System.out.println("O número é PAR!");
        } else {
            System.out.println("O número é ÍMPAR!");
        }

        entrada.close();
    }
}