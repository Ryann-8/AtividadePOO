//8 - Crie um programa que converta uma string fornecida pelo usuário em um número inteiro.
//Trate situações onde a conversão não é possível.

import java.util.Scanner;

public class Quest8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite qualquer coisa: ");
        String numString = sc.nextLine();

        try{
            int numInt = Integer.parseInt(numString);
            System.out.println("Convertido");
        } catch (NumberFormatException e) {
            System.out.println("Não foi possível converter");
        }

    }
}
