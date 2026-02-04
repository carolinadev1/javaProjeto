import java.util.Random;
import java.util.Scanner;

public class Jogo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner (System.in);
        Random random = new Random ();

        int tentativas = 0;
        int numeroDeTentativas = 5;

        while (tentativas < numeroDeTentativas) {
            System.out.println("Digite seu número:");
            int numero = scanner.nextInt();
            tentativas++;

            if(numero == numeroDeTentativas){
                System.out.println("Parabéns, você acertou!");
            } else if (numero < numeroDeTentativas){
                System.out.println("O número é MAIOR.");
            } else {
                System.out.println("O número é menor!");
            }

            if (numero == numeroDeTentativas){
                System.out.println("Você errou todas!");
                break;
            }
        }

        scanner.close();

    }
}