public class Bebida extends Produto {
    private String tamanho;
    
    public Bebida(String nome, double preco, String tamanho) {
        super(nome, preco);
        this.tamanho = tamanho;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void exibirInfo() {
        System.out.println("Nome: " + getNome() + ", Preço: R$" + getPreco() + ", Tamanho: " + tamanho);
    }
    
}
