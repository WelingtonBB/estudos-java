public class ExemploArray {
    public static void main(String[] args) {
        double[] notas = {7.5, 8.0, 6.0, 9.5, 5.5, 4.0};

        System.out.println("Primeira nota: " + notas[0]);
        System.out.println("Quantidade de notas: " + notas.length);

        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i + 1) + ": " + notas[i]);
        }
    }
}
