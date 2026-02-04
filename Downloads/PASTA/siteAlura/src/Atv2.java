/*
Peça ao usuário para inserir dois números inteiros. Compare os números e imprima uma
mensagem indicando se são iguais, diferentes, o primeiro é maior ou o segundo é maior.
*/

import java.util.Scanner;

public class Atv2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro numero: ");
        int numero1 = 0;
        numero1 = scanner.nextInt();
        System.out.println("Digite o segundo numero: ");
        int numero2 = 0;
        numero2 = scanner.nextInt();

        if(numero1 == numero2){
            System.out.println("Os números são iguais.");
        } else{
            System.out.println("Os números são diferentes.");
        }

        scanner.close();

    }
}
