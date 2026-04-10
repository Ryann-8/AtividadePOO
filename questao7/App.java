package questao7;
//7 - Crie:
//
//Uma exceção personalizada: LoginInvalidoException
//Um sistema que:
//Verifique usuário e senha
//O usuário não pode ser nulo
//A senha deve conter no mínimo 8 caracteres, 1 letra maiúsula e 1 número
//Lance exceção se estiver incorreto

public class App {
    public static void main(String[] args) { 
        Usuario usuario1 = new Usuario("Ryan", "12345678");
        Verificador v = new Verificador();
        try {
            v.verificaUsuario(usuario1.getUsuario());
            v.verificaSenha(usuario1.getSenha());
        }catch (LoginInvalidoException e){
            System.out.println("Erro: " + e);
        }
    }
}
