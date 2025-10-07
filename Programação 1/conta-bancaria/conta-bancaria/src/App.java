
public class App {

    public static void main(String[] args) throws Exception {
        ContaBancaria cb1 = new ContaBancaria(1, 0.0);
        Correntista ct = new Correntista("Correntista1", "Porto Alegre");
        cb1.setCorrentista(ct);

        ContaBancaria cb2 = new ContaBancaria(2, 0.0);
        Correntista ct2 = new Correntista("Correntista2", "Novo Hamburgo");
        cb2.setCorrentista(ct2);

        cb1.depositar(1000.0);
        cb1.transferir(150.0, cb2);

        cb1.extrato();
        cb2.extrato();

    }

}
