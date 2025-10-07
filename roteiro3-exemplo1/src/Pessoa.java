public class Pessoa {
    
    private String nome;
    private String endereco;
    private String nacionalidade;
    
    public Pessoa(String nome, String endereco, String nacionalidade) {
        this.nome = nome;
        this.endereco = endereco;
        this.nacionalidade = nacionalidade;
    } 
  
    public String getEndereco() {
        return endereco;
    }
    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
}
