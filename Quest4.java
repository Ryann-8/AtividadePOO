//4 - Crie um vetor com 5 posições:
//
//Permita que o usuário informe um índice
//Mostre o valor armazenado
//
//Tratar:
//
//Índice inválido (ArrayIndexOutOfBoundsException)

import java.util.Scanner;

public class Quest4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] nums = {1,2,3,4,5};
        System.out.println("Digite um indice do array: ");
        int ind = sc.nextInt();

        try {
            System.out.println(nums[ind]);
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Erro: Índice inválido");
        }
    }
}
