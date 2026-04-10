package questao5;

public class Verificador {
    public static void validarIdade(int idade) throws VerificarIdadeException {
        if (idade < 18) {
            throw new VerificarIdadeException("Idade menor que 18 não permitida");
        }else {
            System.out.println("Idade válida");
        }
    }
}
