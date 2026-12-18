/*
Exercício 19
CÁLCULO DE TRIBUTOS DE PRODUTOS (INTERFACES E POLIMORFISMO)

Considere:
Parte A - Criar uma interface ProdutoTributavel com o método calcularImposto().
Parte B - Implementar os tipos de produtos com suas respectivas alíquotas: Alimentação (1%), Saúde e Bem-Estar (1.5%), Vestuário (2.5%) e Cultura (4%).
Parte C - Calcular e exibir o imposto de cada produto de forma polimórfica.

LÓGICA APLICADA:
// Cada categoria implementa a mesma interface ProdutoTributavel, garantindo que todas saibam retornar o valor do seu imposto de acordo com sua regra percentual específica.
*/

import java.util.List;

interface ProdutoTributavel {
    String getNome();
    double getValor();
    double calcularImposto();
}

record Alimentacao(String nome, double valor) implements ProdutoTributavel {
    @Override public String getNome() { return nome; }
    @Override public double getValor() { return valor; }
    @Override public double calcularImposto() { return valor * 0.01; }
}

record SaudeBemEstar(String nome, double valor) implements ProdutoTributavel {
    @Override public String getNome() { return nome; }
    @Override public double getValor() { return valor; }
    @Override public double calcularImposto() { return valor * 0.015; }
}

record Vestuario(String nome, double valor) implements ProdutoTributavel {
    @Override public String getNome() { return nome; }
    @Override public double getValor() { return valor; }
    @Override public double calcularImposto() { return valor * 0.025; }
}

record Cultura(String nome, double valor) implements ProdutoTributavel {
    @Override public String getNome() { return nome; }
    @Override public double getValor() { return valor; }
    @Override public double calcularImposto() { return valor * 0.04; }
}

public class Exercicio19 {
    public static void main(String[] args) {
        List<ProdutoTributavel> produtos = List.of(
            new Alimentacao("Arroz 5kg", 30.0),
            new SaudeBemEstar("Vitamina C", 80.0),
            new Vestuario("Camiseta", 100.0),
            new Cultura("Ingresso Teatro", 120.0)
        );

        for (ProdutoTributavel p : produtos) {
            System.out.printf("%s | Preço: R$ %.2f | Imposto: R$ %.2f%n",
                p.getNome(), p.getValor(), p.calcularImposto());
        }
    }
} 
    

