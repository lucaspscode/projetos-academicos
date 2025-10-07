public class App {
    public static void main(String[] args) throws Exception {
        
        
        Pessoa rodrigo = new Pessoa("Rodrigo");
        Pessoa joao = new Pessoa("João");
        Pessoa maria = new Pessoa("Maria");

        rodrigo.setPai(joao); // João é pai de Rodrigo;
        joao.setFilho(rodrigo); // Rodrigo é filho de João;

        rodrigo.setMae(maria); // Maria é mãe de Rodrigo, e logicamente Rodrigo é filho de Maria

        Pessoa pedro = new Pessoa("Pedro");
        maria.setPai(pedro); // Pedro é pai de Maria
        
        Pessoa avoDeRodrigo = rodrigo.getMae().getPai(); // Avô de Rodrigo
        
        Pessoa netoDePedro = pedro.getFilho().getFilho(); // O neto de Pedro, filho do filho, é Rodrigo

        System.out.println("O nome do avô de Rodrigo é: " + avoDeRodrigo.getNome());
        System.out.println("O nome do neto de Pedro é: " + netoDePedro.getNome());

        Casa casaDoPedro  = new Casa("Rua Riveira", 335);

        pedro.setCasa(casaDoPedro);

        rodrigo.getPai().getPai().getCasa(); // Casa do avô por parte de pai de Rodrigo: null pois não há indicação de avô
        System.out.println("A casa do avô de Rodrigo é: " + rodrigo.getPai().getPai().getCasa());
    }

    // irmão - primo - tio - avó
}
