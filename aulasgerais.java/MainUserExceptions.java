/*
Aula: Entendendo e Tratando Exceptions em Java
CADASTRO DE USUÁRIOS (USERMODEL, USERDAO, OPTIONAL E EXCEÇÃO CUSTOMIZADA)

Considere:
Parte A - Criar uma exceção customizada (UserNotFoundException) estendendo RuntimeException.
Parte B - Criar o modelo UserModel e a camada UserDAO usando List e Optional.orElseThrow() para lançar a exceção caso o ID não exista.
Parte C - Criar um menu interativo usando Enum (MenuOption) e tratar a exceção com try/catch na classe principal.

LÓGICA APLICADA:
// Em vez de retornar 'null' quando um usuário não é encontrado (o que causaria NullPointerException), o DAO usa Optional + orElseThrow() para lançar UserNotFoundException.
// A camada Main captura a exceção com try/catch e exibe uma mensagem amigável sem derrubar o programa.
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Scanner;

class UserNotFoundException extends RuntimeException {
    public UserNotFoundException(String message) {
        super(message);
    }
}

enum MenuOption {
    SAVE, UPDATE, DELETE, FIND_BY_ID, FIND_ALL, EXIT
}

class UserModel {
    private long id;
    private String name;
    private String email;

    public UserModel(long id, String name, String email) {
        this.id = id;
        this.name = name;
        this.email = email;
    }

    public long getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "UserModel{id=" + id + ", name='" + name + "', email='" + email + "'}";
    }
}

class UserDAO {
    private long nextId = 1L;
    private final List<UserModel> models = new ArrayList<>();

    public UserModel save(String name, String email) {
        var user = new UserModel(nextId++, name, email);
        models.add(user);
        return user;
    }

    public UserModel findById(long id) {
        return models.stream()
            .filter(u -> u.getId() == id)
            .findFirst()
            .orElseThrow(() -> new UserNotFoundException("Não existe usuário com o id " + id + " cadastrado"));
    }

    public void delete(long id) {
        var user = findById(id);
        models.remove(user);
    }

    public List<UserModel> findAll() {
        return new ArrayList<>(models);
    }
}

public class MainUserExceptions {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        var dao = new UserDAO();

        while (true) {
            System.out.println("\n1 - Cadastrar | 2 - Buscar por ID | 3 - Excluir | 4 - Listar | 5 - Sair");
            System.out.print("Escolha: ");
            int op = scanner.nextInt();
            scanner.nextLine();

            try {
                switch (op) {
                    case 1 -> {
                        System.out.print("Nome: ");
                        String name = scanner.nextLine();
                        System.out.print("E-mail: ");
                        String email = scanner.nextLine();
                        System.out.println("Salvo: " + dao.save(name, email));
                    }
                    case 2 -> {
                        System.out.print("ID: ");
                        long id = scanner.nextLong();
                        System.out.println("Encontrado: " + dao.findById(id));
                    }
                    case 3 -> {
                        System.out.print("ID para excluir: ");
                        long id = scanner.nextLong();
                        dao.delete(id);
                        System.out.println("Usuário excluído!");
                    }
                    case 4 -> System.out.println("Usuários: " + dao.findAll());
                    case 5 -> {
                        System.out.println("Saindo...");
                        scanner.close();
                        return;
                    }
                    default -> System.out.println("Opção inválida!");
                }
            } catch (UserNotFoundException e) {
                System.out.println("ERRO TRATADO: " + e.getMessage());
            }
        }
    }
}