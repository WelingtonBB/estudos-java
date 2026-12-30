import java.util.Scanner;

public class LacoWhile {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero = 0;

        while (numero != 99) {
            System.out.print("Digite um numero (99 para sair): ");
            numero = entrada.nextInt();
            System.out.println("Voce digitou: " + numero);
        }

        System.out.println("Fim do programa.");
        entrada.close();
    }
}