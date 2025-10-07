
public class Correntista {

    private String nome;
    private String endereco;
    private ContaBancaria contaBancaria;

    public Correntista(String nome, String endereco) {
        this.nome = nome;
        this.endereco = endereco;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public ContaBancaria getContaBancaria() {
        return contaBancaria;
    }

    public void setContaBancaria(ContaBancaria contaBancaria) {
        this.contaBancaria = contaBancaria;
		if(contaBancaria.getcorrentista() == null)
		contaBancaria.setCorrentista(this);
	}

}
