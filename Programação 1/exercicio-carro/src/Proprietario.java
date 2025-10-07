public class Proprietario {
    private String nome;
    private Carro carro; // Exercício 1
    private Endereco endereco; // Exercício 3

    public Proprietario(String nome, Carro carro, Endereco endereco) {
        this.nome = nome;
        this.carro = carro;
        this.endereco = endereco;
        // Exercício 5: Estabelece a associação bidirecional
        if (this.carro != null) {
            this.carro.setProprietario(this);
        }
    }

    public String getNome() {
        return nome;
    }

    // Exercício 1 e Exercício 3
    public void exibirProprietarioCarro() {
        System.out.println("Proprietário: " + nome);
        if (endereco != null) {
            endereco.exibirEndereco();
        }
        if (carro != null) {
            System.out.println("  Carro atual:");
            carro.exibirDetalhes();
        }
    }

    // Exercício 6
    public void trocarCarro(Carro novoCarro) {
        this.carro = novoCarro;
        // Exercício 5: Atualiza a associação bidirecional
        novoCarro.setProprietario(this);
        System.out.println("\n" + nome + " agora tem um novo carro.");
        this.exibirProprietarioCarro();
    }
    
    // Exercício 8
    public void mudarEndereco(String rua, int numero, String cidade) {
        this.endereco = new Endereco(rua, numero, cidade);
    }
}