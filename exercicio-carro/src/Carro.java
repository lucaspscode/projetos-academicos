public class Carro {
    private String nome;
    private int ano;
    private Motor motor;
    private Proprietario proprietario;

    public Carro(String nome, int ano, Motor motor) {
        this.nome = nome;
        this.ano = ano;
        this.motor = motor;
    }

    public String getNome() {
        return nome;
    }

    public Carro compararAno(Carro outroCarro) {
        if (this.ano < outroCarro.ano) {
            return this;
        } else {
            return outroCarro;
        }
    }

    public void exibirDetalhes() {
        System.out.println("Detalhes do Carro:");
        System.out.println("  Nome: " + nome);
        System.out.println("  Ano: " + ano);
        motor.exibirMotor();
        if (proprietario != null) {
            System.out.println("  Proprietário: " + proprietario.getNome());
        }
    }

    public Proprietario getProprietario() {
        return proprietario;
    }

    public void setProprietario(Proprietario proprietario) {
        this.proprietario = proprietario;
    }

    public Motor getMotor() {
        return motor;
    }

    public void substituirMotor(Motor novoMotor) {
        this.motor = novoMotor;
    }
}