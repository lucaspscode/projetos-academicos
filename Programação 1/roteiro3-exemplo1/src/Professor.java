public class Professor extends Pessoa {
    private int codigo;
    private String area;

    public Professor(int codigo, String area, String nome, String endereco, String nacionalidade) {
        super(nome, endereco, nacionalidade);    
        this.codigo = codigo;
        this.area = area;
    }

    public String getArea() {
        return area;
    }

    public void setArea(String area) {
        this.area = area;
    }
    
}
