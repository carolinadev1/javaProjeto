public class Site {
    public static void main (String[] args) {
        System.out.println("Olá! Seja bem vindo(a) ao Screen Match!");
        System.out.println("FILME: INTERESTELAR");

        int ano = 2014;
        System.out.println("Ano de lançamento: " + ano);
        boolean incluidoNoPlano = false;
        double notaDoFilme = 8.1;
        double media = (8.7 + 7.7 + 9.3 )/ 3;
        System.out.println(media);

        String sinopse = """
                A humanidade está ficando sem comida devido a uma praga global. 
                A única esperança é encontrar um novo lar em outra galáxia, usando um "atalho" no espaço chamado buraco de minhoca.
                """;
        System.out.println(sinopse);

        //casting: converter uma variável pra outra.
        int classificao = (int) (media/2);
        System.out.println(classificao);



    }
}