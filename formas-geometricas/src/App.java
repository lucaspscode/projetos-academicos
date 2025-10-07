
import java.util.ArrayList;
import java.util.List;

public class App {
    
    public static void main(String[] args) {
        
        Circulo circulo = new Circulo(3);
        Quadrado quadrado = new Quadrado(4);
        Triangulo triangulo = new Triangulo(4, 5);
        

        List<Forma> formas = new ArrayList<>();
        formas.add(circulo);
        formas.add(quadrado);
        formas.add(triangulo);

        for (Forma forma : formas) {
            forma.descricao();
        }
    }
}
