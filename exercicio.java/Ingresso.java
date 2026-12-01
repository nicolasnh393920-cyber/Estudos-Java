/*
Exercício 15
HIERARQUIA DE INGRESSOS DE CINEMA (HERANÇA E POLIMORFISMO)

Considere:
Parte A - Criar uma superclasse Ingresso contendo os atributos comuns (valor base, nome do filme e se é dublado ou legendado) e o método getValorReal().
Parte B - Criar as subclasses MeiaEntrada (retorna metade do valor) e IngressoFamilia (multiplica o valor pelo número de pessoas e aplica 5% de desconto se for maior que 3 pessoas).
Parte C - Testar os diferentes tipos de ingresso de forma polimórfica na classe principal.

LÓGICA APLICADA:
// A classe Ingresso centraliza os dados comuns e define o comportamento padrão de preço.
// As subclasses herdam essa base via 'extends' e sobrescrevem (@Override) apenas o método getValorReal() para aplicar suas regras específicas de cobrança, evitando duplicação de código.
*/

public class Ingresso {
    protected double valor;
    protected String nomeFilme;
    protected boolean dublado;

    public Ingresso(double valor, String nomeFilme, boolean dublado) {
        this.valor = valor;
        this.nomeFilme = nomeFilme;
        this.dublado = dublado;
    }

    public double getValorReal() {
        return valor;
    }

    public String getNomeFilme() {
        return nomeFilme;
    }

    public boolean isDublado() {
        return dublado;
    }
}

class MeiaEntrada extends Ingresso {

    public MeiaEntrada(double valor, String nomeFilme, boolean dublado) {
        super(valor, nomeFilme, dublado);
    }

    @Override
    public double getValorReal() {
        return valor / 2.0;
    }
}

class IngressoFamilia extends Ingresso {
    private int numeroPessoas;

    public IngressoFamilia(double valor, String nomeFilme, boolean dublado, int numeroPessoas) {
        super(valor, nomeFilme, dublado);
        this.numeroPessoas = numeroPessoas;
    }

    @Override
    public double getValorReal() {
        double total = valor * numeroPessoas;
        if (numeroPessoas > 3) {
            total *= 0.95;
        }
        return total;
    }
}