/*
Aula: Tratando Exceptions - Parte 2
VALIDAÇÃO COM THROWS, MULTI-CATCH E EXCEÇÕES CHECKED/UNCHECKED

Considere:
Parte A - Criar ValidatorException (Checked: estende Exception) e EmptyStorageException (Unchecked: estende RuntimeException).
Parte B - Criar a classe utilitária UserValidator (construtor privado) com verifyModel() lançando ValidatorException via 'throws'.
Parte C - Capturar múltiplas exceções no mesmo bloco usando multi-catch (catch (Ex1 | Ex2 ex)).
*/

class ValidatorException extends Exception {
    public ValidatorException(String message) {
        super(message);
    }
}

class EmptyStorageException extends RuntimeException {
    public EmptyStorageException(String message) {
        super(message);
    }
}

class UserValidator {
    private UserValidator() {}

    public static void verifyModel(final String name, final String email) throws ValidatorException {
        if (stringIsBlank(name) || name.length() <= 1) {
            throw new ValidatorException("O nome deve ter mais que 1 caractere.");
        }
        if (stringIsBlank(email) || !email.contains("@") || !email.contains(".")) {
            throw new ValidatorException("Informe um e-mail válido.");
        }
    }

    private static boolean stringIsBlank(final String value) {
        return value == null || value.isBlank();
    }
}

public class MainExceptionsParte2 {
    public static void main(String[] args) {
        try {
            UserValidator.verifyModel("J", "email-invalido");
        } catch (ValidatorException | EmptyStorageException ex) {
            System.out.println("Erro capturado no multi-catch: " + ex.getMessage());
        }
    }
}