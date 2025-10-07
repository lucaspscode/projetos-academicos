import java.time.Year;

public class Carro {
    // Exercício 6: Atributos privados
    private String marca;
    private String modelo;
    private int anoFabricacao;

    // Exercício 4: Construtor
    public Carro(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;

        if(validarAno(ano)) {
            this.anoFabricacao = ano;
        } else {
            this.anoFabricacao = 1885;
        }
    }

    // Exercício 3: Método exibirDetalhes
    public void exibirDetalhes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + anoFabricacao);
    }

    // Exercício 5: Método atualizarAno
    public void atualizarAno(int novoAno) {
        this.anoFabricacao = novoAno;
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
        return anoFabricacao;
    }

    public void setAno(int ano) {
        this.anoFabricacao = ano;
    }

    // Exercício 7: Método validarAno
    public boolean validarAno(int ano) {
        int anoAtual = Year.now().getValue();
        if (ano > 1885 && ano <= anoAtual) {
            return true;            
        }
        return false;
    }


}