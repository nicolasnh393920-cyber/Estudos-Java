/*
Aula: Entendendo algumas keywords usadas em Java
MODIFICADORES DE ACESSO, STATIC, FINAL E CONSTRUTOR PRIVADO

Considere:
Parte A - Demonstrar a diferença entre atributo de instância (cada objeto tem o seu) e atributo 'static' (compartilhado por todos os objetos da classe).
Parte B - Demonstrar o uso de 'final' em classe (impede herança), em constante (static final) e em parâmetro de método.
Parte C - Demonstrar o modificador de acesso padrão (default/package-private) e o construtor privado.

LÓGICA APLICADA:
// Atributos sem 'static' pertencem ao objeto no Heap (client1 e client2 têm valores independentes).
// Atributos 'static' pertencem à classe e são compartilhados globalmente entre todas as instâncias.
// A palavra 'final' garante imutabilidade (em variáveis) e bloqueia extensões (em classes).
*/

final class ClientKeyword {
    private String name;
    private static String staticName;
    public static final int MAX_CLIENTS = 100;

    public ClientKeyword() {
    }

    public String getName() { return name; }
    public void setName(final String name) { this.name = name; }

    public static String getStaticName() { return staticName; }
    public static void setStaticName(final String param) { staticName = param; }
}

class Utilitario {
    private Utilitario() {
    }

    public static void exibirMensagem() {
        System.out.println("Classe utilitária com construtor privado: chamada sem 'new'!");
    }
}

public class MainKeywords {
    public static void main(String[] args) {
        var client1 = new ClientKeyword();
        client1.setName("João");
        ClientKeyword.setStaticName("Nome Compartilhado");

        var client2 = new ClientKeyword();

        System.out.println("Client 1 (name): " + client1.getName());
        System.out.println("Client 1 (staticName): " + ClientKeyword.getStaticName());
        System.out.println("==============");
        System.out.println("Client 2 (name): " + client2.getName());
        System.out.println("Client 2 (staticName): " + ClientKeyword.getStaticName());
        System.out.println("Constante final: " + ClientKeyword.MAX_CLIENTS);

        Utilitario.exibirMensagem();
    }
}