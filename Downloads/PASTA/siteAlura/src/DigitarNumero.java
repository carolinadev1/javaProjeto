//Crie um programa que solicite ao usuário digitar um número. Se o número for positivo, exiba "Número positivo", caso contrário, exiba "Número negativo".

import java.util.Scanner;

public class DigitarNumero {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int numeroSolicitado = 0;

        while(numeroSolicitado == 0){
            System.out.println("Digite um número:");
            int numero = scanner.nextInt();
            numeroSolicitado++;

            if (numero > 0) {
                System.out.println("Número positivo!");
            } else {
                System.out.println("Número negativo!");
            }
        }

        /*
        ou pode ser assim tbm

        System.out.print("Digite um número: ");
        int numero = scanner.nextInt();

        if (numero > 0) {
            System.out.println("Número positivo");
        } else {
            System.out.println("Número negativo");
        }
        */

        scanner.close();
    }
}
