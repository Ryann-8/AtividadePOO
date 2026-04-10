package questao6;//6 - Crie um classe ContaBancaria
//
//
//- Crie os atributos, cliente, saldo e numero da conta
//- Crie um meódo de sacar
//- Crie um método de depositar
//- Crie uma excecao personalizada SaldoInsuficienteException
//- Caso o cliente tente sacar um valor maior que o saldo deverrá ser lançada a exceção com a mensagem "Saldo insuficiente"

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ContaBancaria conta1 = new ContaBancaria("Ryan", 1500, 12345);
        conta1.depositar(100);
        try {
            conta1.sacar(1400);
        }catch (SaldoInsulficienteException e){
            System.out.println(e.getMessage());
        }
        System.out.println(conta1.getSaldo());
    }
}
