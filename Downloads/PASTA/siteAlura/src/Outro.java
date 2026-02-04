import java.util.Scanner;

public class Outro {
    public static void main(String[] args) {
        Scanner aprendendo = new Scanner(System.in);

        System.out.println("Digite o idioma que você está aprendendo: ");
        String aprendendoIdioma = aprendendo.nextLine();
        System.out.println("Digite a sua idade: ");
        int idade = aprendendo.nextInt();
        System.out.println("Digite a sua altura: ");
        double altura = aprendendo.nextDouble();

        System.out.println("Idioma: " + aprendendoIdioma);
        System.out.println("Idade: " + idade);
        System.out.println("Altura: " + altura);
    }
}
