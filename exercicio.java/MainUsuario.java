public class MainUsuario {
    public static void main(String[] args) {
        Gerente gerente = new Gerente("Carlos", "carlos@empresa.com", "1234");
        Vendedor vendedor = new Vendedor("Ana", "ana@empresa.com", "abcd");
        Atendente atendente = new Atendente("Lucas", "lucas@empresa.com", "9999");

        gerente.realizarLogin();
        gerente.gerarRelatorioFinanceiro();
        gerente.consultarVendas();
        System.out.println("Gerente é admin? " + gerente.isAdministrador());
        gerente.realizarLogoff();

        System.out.println("-----------------------------------");

        vendedor.realizarLogin();
        vendedor.realizarVenda();
        vendedor.realizarVenda();
        vendedor.consultarVendas();
        System.out.println("Vendedor é admin? " + vendedor.isAdministrador());
        vendedor.alterarSenha("novaSenha123");

        System.out.println("-----------------------------------");

        atendente.realizarLogin();
        atendente.receberPagamento(150.0);
        atendente.receberPagamento(80.50);
        System.out.println("Atendente é admin? " + atendente.isAdministrador());
        atendente.fecharCaixa();
    }
}