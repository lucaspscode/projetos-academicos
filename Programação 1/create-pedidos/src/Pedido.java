import java.util.ArrayList;

public class Pedido {
    private int numeroDoPedido;
    private ArrayList<Produto> listaDeProdutos;

    public Pedido(int numeroDoPedido) {
        this.numeroDoPedido = numeroDoPedido;
        this.listaDeProdutos = new ArrayList<>();
    }

    public void adicionaProduto(Produto produto) {
        listaDeProdutos.add(produto);
    }

    public void calculaTotal() {
        double total = 0;

        //Inicia um loop for-each que itera sobre todos os objetos da lista listaDeProdutos.
        for (Produto produto : listaDeProdutos) {

            //Usa o operador instanceof para verificar se o produto atual é uma instância da classe Bebida.
            if (produto instanceof Bebida bebida) {

                //Se for uma Bebida, ele adiciona o preço da bebida ao total e exibe as informações específicas da bebida.
                total += bebida.getPreco();
                produto.exibirInfo();
               
            } else {

                //Se não for uma Bebida, ele trata o produto como um Produto genérico, adiciona seu preço ao total e exibe suas informações.
                total += produto.getPreco();
                produto.exibirInfo();
            }
        }
        System.out.printf("Total do pedido #" + numeroDoPedido + ": R$" + total + "\n" );
    }
}
