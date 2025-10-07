public class Circulo extends FormaBidimensional {
    private double raio;

    public Circulo(double raio) {        
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    @Override
    public double obterArea() {
        return 3.14 * raio * raio;
    }

    public void descricao() {
        System.out.println("Círculo - Raio: " + raio + ", Área: " + obterArea()+"\n");
    }
    
}
