public class Metodos {

    static void saudacao() {
        System.out.println("Ola! Bem-vindo ao Java.");
    }

    static int dobro(int numero) {
        return numero * 2;
    }

    static boolean ehPar(int numero) {
        return numero % 2 == 0;
    }

    public static void main(String[] args) {
        saudacao();
        System.out.println("Dobro de 7: " + dobro(7));
        System.out.println("4 e par? " + ehPar(4));
        System.out.println("7 e par? " + ehPar(7));
    }
}