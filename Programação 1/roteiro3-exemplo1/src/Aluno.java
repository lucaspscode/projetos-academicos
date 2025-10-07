public class Aluno extends Pessoa {
    private int matricula;
    private String curso;

    public Aluno(int matricula, String curso, String nome, String endereco, String nacionalidade) {
        super(nome, endereco, nacionalidade);
        this.matricula = matricula;
        this.curso = curso;
    }

    public String getCurso() {
        return curso;
    }

    public void setCurso(String curso) {
        this.curso = curso;
    }
}
