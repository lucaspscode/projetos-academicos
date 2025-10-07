
public class Pessoa {

    private String nome;
    private Pessoa pai;
    private Pessoa mae;
    private Pessoa filho;
    private Casa casa;

    public Pessoa(String nome) {
        if (nome != null) {
            this.nome = nome; 
        }else {
            this.nome = "anônimo";
        }
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Pessoa getPai() {
        return pai;
    }

    public void setPai(Pessoa pai) {
        this.pai = pai;
        if (pai.getFilho() != this) {
            pai.setFilho(this);
        }
    }

    public Pessoa getMae() {
        return mae;
    }

    public void setMae(Pessoa mae) {
        this.mae = mae;
        mae.setFilho(this);
    }

    public Casa getCasa() {
        return casa;
    }

    public void setCasa(Casa veiculo) {
        this.casa = veiculo;
    }

    public Pessoa getFilho() {
        return filho;
    }

    public void setFilho(Pessoa filho) {
        this.filho = filho;
    }

}
