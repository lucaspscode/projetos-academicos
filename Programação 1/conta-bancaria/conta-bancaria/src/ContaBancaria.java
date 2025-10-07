
public class ContaBancaria {
    //atributos
    private int numero;
    private double saldo;
    private Correntista correntista;

    //construtores
    public ContaBancaria(int numero, double saldo) {
        this.numero = numero;
        this.saldo = saldo;
    }

    public ContaBancaria(int numero, double saldo, Correntista correntista) {
        this.numero = numero;
        this.saldo = saldo;
        this.correntista = correntista;
    }

    public int getNumero() {
        return numero;
    }

    public double getSaldo() {
        return saldo;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public void depositar(double valor) {
        saldo = saldo + valor;
    }

    public void retirar(double valor) {
        if (valor > saldo) {
            System.out.println("Saldo Insuficiente... "); 
        }else {
            saldo = saldo - valor;
        }
    }

    public void transferir(double valor, ContaBancaria cDestino) {
        if (valor > saldo) {
            System.out.println("Saldo insuficiente...");
        } else {
            saldo = saldo - valor;
            cDestino.depositar(valor);
        }
    }

    public Correntista getcorrentista() {
        return correntista;
    }

    public void setCorrentista(Correntista correntista) {
        this.correntista = correntista;
        if(correntista.getContaBancaria() == null)
        correntista.setContaBancaria(this);
    }

    /* Operação de Extrato */
    public void extrato() {
        System.out.println(correntista.getNome() + " seu saldo é " + saldo);
    }

}
