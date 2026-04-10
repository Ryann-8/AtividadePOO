//10 - Escreva um programa que utilize a classe SimpleDateFormat para converter strings em datas,
//tratando formatos de data inválidos.


import java.text.SimpleDateFormat;
import java.util.Date;
import java.text.ParseException;
import java.util.Scanner;

public class Quest10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");

        System.out.print("Digite uma data [dd/MM/yyyy]: ");
        String hoje = sc.nextLine();


        try{
            Date data = sdf.parse(hoje);
            System.out.println("Dentro do try");
        } catch (ParseException e) {
            System.out.println("Formato de data errado");
        }
    }
}
