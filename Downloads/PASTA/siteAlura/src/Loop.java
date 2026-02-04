import java.util.Scanner;

public class Loop{
    public static void main(String[] args) {
        Scanner Leitura = new Scanner(System.in); //ele vai escanear
        double nota = 0, mediaDasNotas = 0;

        for (int i = 0; i < 3; i++) {
            System.out.println("Comente a sua avaliação sobre o filme: ");
            nota = Leitura.nextDouble();
            mediaDasNotas += nota;
        }

        System.out.println("Média de avaliação: " + mediaDasNotas/3);
    }
}