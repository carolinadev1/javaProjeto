import java.util.Scanner;

public class Leitura {
    public static void main(String[] args) {
        Scanner Leitura = new Scanner(System.in);

        System.out.println("Digite seu filme favorito: ");
        String filme = Leitura.nextLine();
        System.out.println("Digite o ano de lançamento: ");
        int ano = Leitura.nextInt();
        System.out.println("Comente a sua avaliação sobre o filme: ");
        double avaliacao = Leitura.nextDouble();

        //System.out.println("O ano de lançamento de " + filme + " é " + ano + " e sua avaliação foi " + avalicaoDoFilme);

        System.out.println(filme);
        System.out.println(ano);
        System.out.println(avaliacao);

    }
}