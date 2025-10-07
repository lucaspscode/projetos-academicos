public class App {
    public static void main(String[] args) throws Exception {
        
        System.out.println("Sistema de Pedidos");

        Produto produto1 = new Produto("Hambúrguer", 20.0);
        Produto produto2 = new Produto("Batata Frita", 10.0);

        Bebida bebida1 = new Bebida("Refrigerante", 8.0, "500ml");
        Bebida bebida2 = new Bebida("Suco Natural", 12.0, "300ml");

        System.out.println();

        Pedido pedido1 = new Pedido(1);
        pedido1.adicionaProduto(produto1);
        pedido1.adicionaProduto(bebida1);
        pedido1.calculaTotal();

        System.out.println();

        Pedido pedido2 = new Pedido(2);
        pedido2.adicionaProduto(produto2);
        pedido2.adicionaProduto(bebida2);
        pedido2.calculaTotal();
    }
}