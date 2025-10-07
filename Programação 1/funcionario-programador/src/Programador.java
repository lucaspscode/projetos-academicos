public class Programador extends Funcionario {
    
    private String[] linguagem = new String[2];

    public Programador(String nome, String departamento, double salario, String linguagem) {
        super(nome, departamento, salario);
        this.linguagem[0] = linguagem;    
    }

    public String getLinguagem() {
        return linguagem[0];
    }
    
    public void setLinguagem(String linguagem) {
        this.linguagem[1] = linguagem;
    }

    public void exibirDetalhesProgramador() {
        super.exibirDetalhesFuncionario();
        System.out.println("Linguagem de Programação: " + linguagem[0]);
    }
}
