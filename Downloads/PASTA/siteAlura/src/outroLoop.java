import java.util.Scanner;

public class outroLoop {
    public static void main(String[] args) {
        Scanner Leitura = new Scanner(System.in);
        int totalNotas = 0;
        double nota = 0, mediaDasNotas = 0;

        while (nota != -1){
            System.out.println("Comente a sua avaliação sobre o filme: ");
            nota = Leitura.nextDouble();

            if(nota != -1){
                mediaDasNotas += nota;
                totalNotas++;
            }
        }
        System.out.println("Média de avaliação: " + mediaDasNotas/3);
    }
}
