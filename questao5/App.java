package questao5;

//5 - Crie um método que:
//
//Receba uma idade
//Lance uma exceção se a idade for menor que 18
//
//Requisitos:
//
//Use throw
//Mensagem: "Acesso negado. Idade mínima: 18 anos"

public class App {
    public static void main(String[] args) {
        Verificador verificador = new Verificador();
        try {
            verificador.validarIdade(19);
        } catch (VerificarIdadeException e) {
            System.out.println(e.getMessage());
        }
    }
}
