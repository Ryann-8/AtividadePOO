package questao3.calculadora;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Calculadora calculadora = new Calculadora();
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero inteiro: ");
        String numString = sc.nextLine();
        System.out.print("Digite um numero inteiro: ");
        String numString2 = sc.nextLine();

        calculadora.soma(numString,numString2);
        System.out.println("------------");
        calculadora.subitrai(numString,numString2);
        System.out.println("------------");
        calculadora.multiplica(numString,numString2);
        System.out.println("------------");
        calculadora.divide(numString,numString2);


    }

}
