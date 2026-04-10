package questao6;

public class ContaBancaria {
    private String cliente;
    private double saldo;
    private int numeroDaConta;



    public ContaBancaria(String cliente, double saldo, int numeroDaConta) {
        this.cliente = cliente;
        this.saldo = saldo;
        this.numeroDaConta = numeroDaConta;
    }


    public void depositar(double valor){
        this.saldo += valor;
        System.out.println("Deposito realizado");
    }

    public void sacar(double valor) throws SaldoInsulficienteException{
        if (valor > this.saldo){
            throw new SaldoInsulficienteException("Saldo insulficiente");
        }else {
            this.saldo -= valor;
            System.out.println("Saque realizado");
        }
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public double getSaldo() {
        return saldo;
    }

    public int getNumeroDaConta() {
        return numeroDaConta;
    }

    public void setNumeroDaConta(int numeroDaConta) {
        this.numeroDaConta = numeroDaConta;
    }
}
