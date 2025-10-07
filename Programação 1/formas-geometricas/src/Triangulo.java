public class Triangulo extends FormaBidimensional {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {        
        this.base = base;
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public double getAltura() {
        return altura;
    }

    @Override
    public double obterArea() {
        return (base * altura) / 2;
    }

    public void descricao() {
        System.out.println("Triângulo - Base: " + base + ", Altura: " + altura + ", Área: " + obterArea()+"\n");
    }
    
}
