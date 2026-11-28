/*
Nesta aula introdutória aprendi dois conceitos em Java que são: Herança e Polimorfismo.

Herança: É quando uma subclasse (filha) herda as características da superclasse (mãe) sem precisar do famoso: copia e cola.
Os códigos ficam mais polidos, enxutos, simples e economizamos muitas linhas ao utilizá-las.
Polimorfismo: Poli = Muitas. Morfismo: Formas. Polimorfismo, então, significa "Múltiplas formas" (de responder à mesma mensagem).

O professor utilizou de analogia o cartão de crédito e débito para explicar como aplicamos estes conceitos no código.
*/

public class MainCartao {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE PAGAMENTO (POLIMORFISMO EM AÇÃO) ===\n");

        // 1. Criando um cartão de Débito com R$ 100 de saldo na conta
        Cartao meuDebito = new CartaoDebito("Nicolas", "1111-2222-3333-4444", 100.0);

        // 2. Criando um cartão de Crédito com R$ 500 de limite de fatura
        Cartao meuCredito = new CartaoCredito("Nicolas", "5555-6666-7777-8888", 500.0);

        // 3. A Maquininha cobra R$ 60,00 no DÉBITO:
        System.out.println("Tentativa 1: Pagamento via Débito");
        meuDebito.processarPagamento(60.0);

        System.out.println("\n--------------------------------------------------\n");

        // 4. A Maquininha cobra R$ 60,00 no CRÉDITO:
        System.out.println("Tentativa 2: Pagamento via Crédito");
        meuCredito.processarPagamento(60.0);
    }
}