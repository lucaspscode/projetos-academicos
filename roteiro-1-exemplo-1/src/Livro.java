public class Livro {

    // ATRIBUTOS
    private String titulo;
    private String autor;
    private int ano;

    Livro(String novoTitulo,
          String novoAutor,
          int novoAno){

        this.titulo = novoTitulo;
        this.autor = novoAutor;
        this.setAno(novoAno);
    }

    // Método / Comportamento
    void setAno(int novoAno) {
        if(novoAno<=2025) {
            this.ano = novoAno;
        }        
    }

    String getFicha(){
        String frase;
        frase = "Livro: " + this.titulo + ", autor: " + this.autor + 
                ", ano de publicação: "  + this.ano;

        return frase;
    }

    int getIdade(int anoAtual) {
        return anoAtual - this.ano;
    }
    
}
