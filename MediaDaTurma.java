public class MediaDaTurma {
    public static void main(String[] args) {

        double[] notas = {7.5, 8.0, 6.0, 9.5, 5.5};

        // 1. Criar variável soma
        double soma = 0;

        // 2. Percorrer o array e somar as notas
        for (int i = 0; i < notas.length; i++) {
            soma += notas[i];
        }

        // 3. Calcular e mostrar a média
        double media = soma / notas.length;

        System.out.println("A média das notas é: " + media);
    }
}