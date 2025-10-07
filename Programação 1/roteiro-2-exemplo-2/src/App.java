public class App {
    public static void main(String[] args) throws Exception {
        
        // Método principal para teste CARRO
        Carro carro = new Carro("Toyota", "Corolla", 2020);
        carro.exibirDetalhes();

        System.out.println("\nAno válido? " + carro.validarAno(carro.getAno()));

        carro.atualizarAno(1880);
        System.out.println("\nAno atualizado: " + carro.getAno());

        if(!carro.validarAno(carro.getAno())) {
            System.out.println("O ano do carro é inválido. Deve ser maior que 1885 e menor ou igual ao ano atual.");
        } else {
            System.out.println("O ano do carro é válido.");
        }

        // Método principal para teste PESSOA
        Pessoa pessoa = new Pessoa("Lucas", 1996);
        pessoa.exibirDetalhes();

        System.out.println("\nIdade: " + pessoa.calcularIdade()+" anos");
        System.out.println("Nome Formatado " + pessoa.exibirNomeFormatado());
    }
}