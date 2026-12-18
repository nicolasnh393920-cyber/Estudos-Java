/*
Exercício 22
FORMATADOR E VALIDADOR DE TELEFONE FIXO E CELULAR

Considere:
Parte A - Extrair apenas os dígitos numéricos da entrada usando Regex (replaceAll("\\D", "")).
Parte B - Identificar o tipo pelo tamanho: Fixo (8 ou 10 dígitos) e Celular (9 ou 11 dígitos), ou inválido.
Parte C - Retornar o número no padrão correto, corrigindo máscaras incorretas ou informando se já estava formatado.
*/

import java.util.Scanner;

public class Exercicio22 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Digite o telefone (com ou sem formatação): ");
        String entrada = scanner.nextLine().trim();

        String apenasNumeros = entrada.replaceAll("\\D", "");
        String formatado;
        String tipo;

        switch (apenasNumeros.length()) {
            case 8 -> {
                tipo = "Telefone Fixo (sem DDD)";
                formatado = apenasNumeros.replaceFirst("(\\d{4})(\\d{4})", "$1-$2");
            }
            case 10 -> {
                tipo = "Telefone Fixo (com DDD)";
                formatado = apenasNumeros.replaceFirst("(\\d{2})(\\d{4})(\\d{4})", "($1)$2-$3");
            }
            case 9 -> {
                tipo = "Celular (sem DDD)";
                formatado = apenasNumeros.replaceFirst("(\\d{5})(\\d{4})", "$1-$2");
            }
            case 11 -> {
                tipo = "Celular (com DDD)";
                formatado = apenasNumeros.replaceFirst("(\\d{2})(\\d{5})(\\d{4})", "($1)$2-$3");
            }
            default -> {
                System.out.println("Entrada inválida: não corresponde a um número de telefone válido.");
                scanner.close();
                return;
            }
        }

        if (entrada.equals(formatado)) {
            System.out.println("Já estava formatado! Tipo: " + tipo + " -> " + formatado);
        } else {
            System.out.println("Tipo: " + tipo + " | Formatado/Corrigido: " + formatado);
        }

        scanner.close();
    }
}