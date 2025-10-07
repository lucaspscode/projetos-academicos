public class Motor {
    private int potencia;
    private String tipo;

    public Motor(int potencia, String tipo) {
        this.potencia = potencia;
        this.tipo = tipo;
    }

    public void exibirMotor() {
        System.out.println("Detalhes do Motor:");
        System.out.println("  Potência: " + potencia + " cv");
        System.out.println("  Tipo: " + tipo);
    }
}