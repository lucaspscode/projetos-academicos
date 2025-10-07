public class App {
    public static void main(String[] args) throws Exception {
        
        Programador prog = new Programador("Ana", "Desenvolvimento", 7000.0, "Java");
        prog.exibirDetalhesProgramador();

        Programador prog2 = new Programador("Carlos", "Desenvolvimento", 7500.0, "Python");
        prog2.exibirDetalhesProgramador();
    }
}
