//2- Peça ao usuário para digitar um número inteiro:
//
//Converta usando Integer.parseInt()
//Trate erro caso o usuário digite texto
//
//Exceção esperada: NumberFormatException

import java.util.Scanner;

public class Quest2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite um numero inteiro: ");
        String numString = sc.nextLine();

        try {
            int numInt = Integer.parseInt(numString);
            System.out.println("Número digitado: " + numInt);
        }catch (NumberFormatException e){
            System.out.println("Erro: Valor inválido, digite apenas um número inteiro");
        }

    }
}
