public class Quadrado extends FormaBidimensional {
    private double lado;

    public Quadrado(double lado) {        
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    @Override
    public double obterArea() {
        return lado * lado;
    }

    public void descricao() {
        System.out.println("Quadrado - Lado: " + lado + ", Área: " + obterArea()+"\n");
    }
}
