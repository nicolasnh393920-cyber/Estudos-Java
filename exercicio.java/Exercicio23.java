/*
Exercício 23
GERADOR DE JSON, XML E YAML A PARTIR DE ENTRADAS DINÂMICAS

Considere:
Parte A - Ler N entradas no padrão NOME_CAMPO;VALOR;TIPO até o usuário digitar 'sair'.
Parte B - Suportar tipos: texto, data, datahora, inteiro, decimal, booleano e array.
Parte C - Construir e exibir as saídas formatadas em JSON, XML e YAML usando StringBuilder.
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

record Campo(String nome, String valor, String tipo) {}

public class Exercicio23 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Campo> campos = new ArrayList<>();

        System.out.println("Informe os campos no padrão NOME;VALOR;TIPO (ou digite 'sair' para finalizar):");
        while (true) {
            String linha = scanner.nextLine().trim();
            if (linha.equalsIgnoreCase("sair")) break;

            String[] partes = linha.split(";");
            if (partes.length == 3) {
                campos.add(new Campo(partes[0].trim(), partes[1].trim(), partes[2].trim().toLowerCase()));
            } else {
                System.out.println("Formato inválido! Use: NOME;VALOR;TIPO");
            }
        }

        System.out.println("\n=== JSON ===");
        System.out.println(gerarJson(campos));

        System.out.println("\n=== XML ===");
        System.out.println(gerarXml(campos));

        System.out.println("\n=== YAML ===");
        System.out.println(gerarYaml(campos));

        scanner.close();
    }

    private static String gerarJson(List<Campo> campos) {
        StringBuilder sb = new StringBuilder("{\n");
        for (int i = 0; i < campos.size(); i++) {
            Campo c = campos.get(i);
            String val = switch (c.tipo()) {
                case "inteiro", "decimal", "booleano" -> c.valor();
                case "array" -> "[" + c.valor() + "]";
                default -> "\"" + c.valor() + "\"";
            };
            sb.append("  \"").append(c.nome()).append("\": ").append(val);
            if (i < campos.size() - 1) sb.append(",");
            sb.append("\n");
        }
        return sb.append("}").toString();
    }

    private static String gerarXml(List<Campo> campos) {
        StringBuilder sb = new StringBuilder("<dados>\n");
        for (Campo c : campos) {
            sb.append("  <").append(c.nome()).append(">").append(c.valor()).append("</").append(c.nome()).append(">\n");
        }
        return sb.append("</dados>").toString();
    }

    private static String gerarYaml(List<Campo> campos) {
        StringBuilder sb = new StringBuilder();
        for (Campo c : campos) {
            sb.append(c.nome()).append(": ").append(c.valor()).append("\n");
        }
        return sb.toString();
    }
}