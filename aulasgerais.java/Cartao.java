/*
Nesta aula introdutória aprendi dois conceitos em Java que são: Herança e Polimorfismo.

Herança: É quando uma subclasse (filha) herda as características da superclasse (mãe) sem precisar do famoso: copia e cola.
Os códigos ficam mais polidos, enxutos, simples e economizamos muitas linhas ao utilizá-las.
Polimorfismo: Poli = Muitas. Morfismo: Formas. Polimorfismo, então, significa "Multíplas formas" (de responder à mesma mensagem).

O professor utilizou de analogia o cartão de crédito e débito para explicar como aplicamos estes conceitos no código.

*/

/*
TABELA 1: SUPERCLASSE (MÃE)
Papel: Centralizar atributos e comportamentos comuns a todos os cartões.
Conceito: Base para a Herança.
*/

public class Cartao {
    // 'protected' permite que as classes filhas (herdeiras) acessem esses dados
    protected String titular;
    protected String numero;
    protected double saldoDisponivel;

    // Construtor da classe mãe
    public Cartao(String titular, String numero, double saldoDisponivel) {
        this.titular = titular;
        this.numero = numero;
        this.saldoDisponivel = saldoDisponivel;
    }

    // Método que será compartilhado e sobrescrito pelas filhas
    public void processarPagamento(double valor) {
        System.out.println("Processando pagamento genérico no valor de R$ " + valor);
    }

    public double getSaldoDisponivel() {
        return saldoDisponivel;
    }
}