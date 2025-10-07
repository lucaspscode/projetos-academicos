public class App {
    public static void main(String[] args) throws Exception {
        
        Livro livro1;
        livro1 = new Livro("Eu robô","Asimov", 1950);
        livro1.setAno(2030);
        String ficha;
        ficha = livro1.getFicha();
        System.out.println(ficha);
        System.out.println("Idade do livro: "+livro1.getIdade(2025)+" anos.");

        Livro livro2;
        livro2 = new Livro("Robôs e o Império", "Asimov", 1955);
        ficha = livro2.getFicha();
        System.out.println(ficha);

        int vetorDeNumeros[] = new int[5];

        Livro biblioteca[] = new Livro[5];

        biblioteca[0] = livro1;
        biblioteca[1] = new Livro("Metamorfose", "Kafka", 1915);

        for(Livro livro : biblioteca) {
            System.out.println(livro.getFicha());
        }

        for(int indice = 0; indice < biblioteca.length; indice++) {
            Livro livro = biblioteca[indice];
            System.out.println(livro.getFicha());
        }
    }
}
