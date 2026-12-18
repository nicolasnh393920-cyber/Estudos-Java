/*
Exercício 21
CALCULADORA DE SOMA E SUBTRAÇÃO COM ENTRADA SEPARADA POR VÍRGULAS

Considere:
Parte A - Ler todos os números informados pelo usuário em uma única linha separados por vírgula.
Parte B - Permitir escolher entre soma ou subtração e processar os valores usando String.split() e Streams.
*/

import java.util.Arrays;
import java.util.Scanner;

public class Exercicio21 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Digite os números separados por vírgula (ex: 10, 5, 2): ");
        String entrada = scanner.nextLine();

        double[] numeros = Arrays.stream(entrada.split(","))
            .map(String::trim)
            .mapToDouble(Double::parseDouble)
            .toArray();

        System.out.print("Escolha a operação (1 - Soma | 2 - Subtração): ");
        int opcao = scanner.nextInt();

        double resultado = numeros[0];
        for (int i = 1; i < numeros.length; i++) {
            if (opcao == 1) {
                resultado += numeros[i];
            } else if (opcao == 2) {
                resultado -= numeros[i];
            }
        }

        System.out.println("Resultado: " + resultado);
        scanner.close();
    }
}