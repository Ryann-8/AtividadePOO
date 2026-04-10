package questao7;

public class Verificador {

    public void verificaUsuario(String usuario){
        if (usuario == null){
            throw new LoginInvalidoException("O usuario não pode ser nulo!!!");
        }
    }



    public void verificaSenha(String senha){
        if(senha == null || senha.isEmpty()){
            throw new LoginInvalidoException("A senha não pode ser vazia");
        }if (senha.length()<8){
            throw new LoginInvalidoException("A senha deve conter pelo menos 8 caracteres");
        }
        boolean temMaiuscula = senha.chars().anyMatch(Character::isUpperCase);
        if (!temMaiuscula) {
            throw new LoginInvalidoException("A senha deve conter pelo menos 1 letra maiúscula.");
        }
        boolean temNumero = senha.chars().anyMatch(Character::isDigit);
        if (!temNumero) {
            throw new LoginInvalidoException("A senha deve conter pelo menos 1 número.");
        }
    }
}
