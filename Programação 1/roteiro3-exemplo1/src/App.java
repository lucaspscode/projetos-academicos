public class App {
    public static void main(String[] args) throws Exception {
        
        
        Pessoa rodrigo = new Pessoa("Rodrigo", "Rua A, 123", "Brasileiro");
        System.out.println("Endereço inicial: " + rodrigo.getEndereco());

        Aluno rafael = new Aluno(12345, "Engenharia", "Rafael", "Rua B, 456", "Brasileiro");
        System.out.println("Curso inicial: " + rafael.getCurso());
    }
}
