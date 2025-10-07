import java.time.Year;

public class Pessoa {
    // Atributos privados
    private String nome;
    private int anoNascimento;

    // Construtor
    public Pessoa(String nome, int anoNascimento) {
        this.nome = nome;
        this.anoNascimento = anoNascimento;
    }

    // Método exibirDetalhes
    public void exibirDetalhes() {
        System.out.println("Nome: " + nome);
        System.out.println("Ano Nascimento: " + anoNascimento);
    }

    // Métodos get e set
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getAnoNascimento() {
        return anoNascimento;
    }

    public void setAnoNascimento(int anoNascimento) {
        this.anoNascimento = anoNascimento;
    }

    // Método calcularIdade
    public int calcularIdade() {
        int anoAtual = Year.now().getValue();
        return anoAtual - anoNascimento;
    }

    // Método exibirNomeFormatado
    public String exibirNomeFormatado() {
        return nome.toUpperCase();
    }

    // Método principal para teste
    public static void main(String[] args) {
        Pessoa pessoa = new Pessoa("Lucas", 1996);
        pessoa.exibirDetalhes();

        System.out.println("\nIdade: " + pessoa.calcularIdade()+" anos");
        System.out.println("Nome Formatado " + pessoa.exibirNomeFormatado());
    }
}