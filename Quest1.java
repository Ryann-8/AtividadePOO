//1- Crie um programa que:
//
//Solicite dois números ao usuário
//Realize a divisão entre eles
//Trate a exceção caso o divisor seja zero
//
//Requisitos:
//
//Use try/catch
//Exiba mensagem amigável ao usuário

import java.util.Scanner;

public class Quest1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite o dividendo: ");
        int num1 = sc.nextInt();
        System.out.print("Digite o divisor: ");
        int num2 = sc.nextInt();
        try{
            int quociente = num1/num2;
            System.out.println("Resultado: " + quociente);
        }catch (ArithmeticException e){
            System.out.println("Erro: / por zero");
        }

    }

}
