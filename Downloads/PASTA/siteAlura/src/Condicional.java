public class Condicional {
    public static void main(String[] args) {
        int ano = 2014;
        boolean incluidoNoPlano = true;
        double notaDoFilme = 8.1;
        String tipoDoPlano = "plus";

        if (ano >= 2022) {
            System.out.println("Lançamento que os cliente estão amando!");
        } else {
            System.out.println("Filme retrô que vale a pena olhar!");
        }

        if (incluidoNoPlano == true && tipoDoPlano.equals("plus")){
            System.out.println("Filme liberado, chefia!");
        } else {
            System.out.println("Pague-me o alguel! (Sr. Barriga)");
        }

    }
}
