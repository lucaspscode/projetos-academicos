import java.time.Year;

public class Carro {
    // Exercício 6: Atributos privados
    private String marca;
    private String modelo;
    private int ano;

    // Exercício 4: Construtor
    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    // Exercício 3: Método exibirDetalhes
    public void exibirDetalhes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }

    // Exercício 5: Método atualizarAno
    public void atualizarAno(int novoAno) {
        this.ano = novoAno;
    }

    // Exercício 6: Métodos get e set
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getAno() {
        return ano;
    }

    public void setAno(int ano) {
        this.ano = ano;
    }

    // Exercício 7: Método validarAno
    public String validarAno() {
        int anoAtual = Year.now().getValue();
        if (ano <= 1885 || ano > anoAtual) {
            return "Ano inválido! O ano deve estar entre 1886 e " + anoAtual + ".";            
        }
        return "Ano válido!";
    }

    // Método principal para teste
    public static void main(String[] args) {
        Carro carro = new Carro("Toyota", "Corolla", 2020);
        carro.exibirDetalhes();

        System.out.println("\nAno válido? " + carro.validarAno());

        carro.atualizarAno(1880);
        System.out.println("\nAno atualizado: " + carro.getAno());
        System.out.println("Ano válido? " + carro.validarAno());
    }
}