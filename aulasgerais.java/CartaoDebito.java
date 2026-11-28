/*
TABELA 2: SUBCLASSE FILHA 1
Papel: Representar o Cartão de Débito.
Conceitos: 
- Herança (extends Cartao): herda os atributos da mãe sem reescrevê-los.
- Polimorfismo (@Override): altera o comportamento do método processarPagamento.
*/

public class CartaoDebito extends Cartao {

    // 'super' chama o construtor da mãe Cartao para preencher os dados
    public CartaoDebito(String titular, String numero, double saldoConta) {
        super(titular, numero, saldoConta);
    }

    // POLIMORFISMO: O Débito responde ao pagamento descontando da conta corrente!
    @Override
    public void processarPagamento(double valor) {
        if (saldoDisponivel >= valor) {
            saldoDisponivel -= valor;
            System.out.println("[DÉBITO] Pagamento de R$ " + valor + " aprovado! Descontado da conta de " + titular);
            System.out.println("Saldo restante na conta: R$ " + saldoDisponivel);
        } else {
            System.out.println("[DÉBITO] Pagamento recusado para " + titular + "! Saldo insuficiente.");
        }
    }
}