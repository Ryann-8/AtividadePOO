package questao3.calculadora;
//3 - Crie uma calculadora simples que:
//Receba dois números e uma operação (+, -, *, /)
//Trate:
//Entrada inválida
//Divisão por zero
//
//Requisitos:
//
//Use múltiplos catch
//Use finally para exibir mensagem: "Operação finalizada"

public class Calculadora {

    public void soma(String num1, String num2){
        try {
            int numInt = Integer.parseInt(num1);
            int numInt2 = Integer.parseInt(num2);
            System.out.println("Resultado da soma: " + (numInt + numInt2));
        }catch (NumberFormatException e){
            System.out.println("Erro: Valor inválido, digite apenas um número inteiro");
        }finally {
            System.out.println("Operação finalizada");
        }
    }

    public void subitrai(String num1, String num2){
        try {
            int numInt = Integer.parseInt(num1);
            int numInt2 = Integer.parseInt(num2);
            System.out.println("Resultado da subtração: " + (numInt - numInt2));
        }catch (NumberFormatException e){
            System.out.println("Erro: Valor inválido, digite apenas um número inteiro");
        }finally {
            System.out.println("Operação finalizada");
        }
    }

    public void multiplica(String num1, String num2){
        try {
            int numInt = Integer.parseInt(num1);
            int numInt2 = Integer.parseInt(num2);
            System.out.println("Resultado da multiplicação: " + (numInt * numInt2));
        }catch (NumberFormatException e){
            System.out.println("Erro: Valor inválido, digite apenas um número inteiro");
        }finally {
            System.out.println("Operação finalizada");
        }
    }

    public void divide(String num1, String num2) {
        try {
            int numInt = Integer.parseInt(num1);
            int numInt2 = Integer.parseInt(num2);
            System.out.println("Resultado da divisão: " + (numInt / numInt2));
        } catch (NumberFormatException e) {
            System.out.println("Erro: Valor inválido, digite apenas um número inteiro");
        } catch (ArithmeticException e) {
            System.out.println("Erro: / por zero");
        }
        finally {
            System.out.println("Operação finalizada");

        }
    }
}
