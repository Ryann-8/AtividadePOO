//9 - Crie um programa que solicite ao usuário uma string e verifique se ela é null.
//Se for, tente acessar seu comprimento e trate o erro resultante.

import java.util.Objects;
import java.util.Scanner;

public class Quest9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Digite uma frase: ");
        String frase = sc.nextLine();

        if (frase.isEmpty()){
            frase = null;
            try{
                System.out.println(frase.length());
            }catch (NullPointerException e){
                System.out.println("Frase nula!!!!!!");
            }
        }else {
            System.out.println("Frase digitada: " + frase);
        }
    }
}
