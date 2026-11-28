/*
TABELA 3: SUBCLASSE FILHA 2
Papel: Representar o Cartão de Crédito.
Conceitos: 
- Herança (extends Cartao): reaproveita o DNA base de cartão.
- Polimorfismo (@Override): mesma função, mas cobra na fatura de crédito.
*/

public class CartaoCredito extends Cartao {

    public CartaoCredito(String titular, String numero, double limiteTotal) {
        super(titular, numero, limiteTotal);
    }

    // POLIMORFISMO: O Crédito responde ao pagamento usando o limite da fatura!
    @Override
    public void processarPagamento(double valor) {
        if (saldoDisponivel >= valor) {
            saldoDisponivel -= valor;
            System.out.println("[CRÉDITO] Pagamento de R$ " + valor + " aprovado! Lançado na fatura de " + titular);
            System.out.println("Limite restante no cartão de crédito: R$ " + saldoDisponivel);
        } else {
            System.out.println("[CRÉDITO] Pagamento recusado para " + titular + "! Limite excedido.");
        }
    }
}