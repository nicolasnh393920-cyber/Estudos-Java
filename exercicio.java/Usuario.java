/*
Exercício 17
HIERARQUIA DE USUÁRIOS DO SISTEMA (Herança e Polimorfismo - exercício prosposto pelo professor)

Considere:
Parte A - Criar uma superclasse abstrata Usuario com nome, email, senha e administrador, além dos métodos comuns: realizarLogin, realizarLogoff, alterarDados e alterarSenha.
Parte B - Criar as subclasses Gerente (administrador sempre verdadeiro; métodos gerarRelatorioFinanceiro e consultarVendas), Vendedor (administrador sempre falso, quantidadeVendas; métodos realizarVenda e consultarVendas) e Atendente (administrador sempre falso, valorEmCaixa; métodos receberPagamento e fecharCaixa).
Parte C - Testar os diferentes perfis de usuário na classe principal MainUsuario.

LÓGICA APLICADA:
// A superclasse Usuario centraliza os dados de autenticação e ações comuns a todos os perfis, evitando repetição de código.
// O atributo 'administrador' é definido automaticamente no construtor de cada subclasse (true para Gerente, false para Vendedor e Atendente) e não possui setter público para garantir a integridade da regra de negócio.
*/

public abstract class Usuario {
    protected String nome;
    protected String email;
    protected String senha;
    protected boolean administrador;

    public Usuario(String nome, String email, String senha, boolean administrador) {
        this.nome = nome;
        this.email = email;
        this.senha = senha;
        this.administrador = administrador;
    }

    public String getNome() { return nome; }
    public String getEmail() { return email; }
    public boolean isAdministrador() { return administrador; }

    public void realizarLogin() {
        System.out.println(nome + " realizou login no sistema.");
    }

    public void realizarLogoff() {
        System.out.println(nome + " realizou logoff do sistema.");
    }

    public void alterarDados(String novoNome, String novoEmail) {
        this.nome = novoNome;
        this.email = novoEmail;
        System.out.println("Dados atualizados para: " + nome + " (" + email + ")");
    }

    public void alterarSenha(String novaSenha) {
        this.senha = novaSenha;
        System.out.println("Senha de " + nome + " alterada com sucesso.");
    }
}

class Gerente extends Usuario {

    public Gerente(String nome, String email, String senha) {
        super(nome, email, senha, true);
    }

    public void gerarRelatorioFinanceiro() {
        System.out.println("Gerente " + nome + " gerou o relatório financeiro.");
    }

    public void consultarVendas() {
        System.out.println("Gerente " + nome + " consultou o relatório geral de vendas.");
    }
}

class Vendedor extends Usuario {
    private int quantidadeVendas;

    public Vendedor(String nome, String email, String senha) {
        super(nome, email, senha, false);
        this.quantidadeVendas = 0;
    }

    public int getQuantidadeVendas() { return quantidadeVendas; }

    public void realizarVenda() {
        this.quantidadeVendas++;
        System.out.println("Vendedor " + nome + " realizou uma venda! Total: " + quantidadeVendas);
    }

    public void consultarVendas() {
        System.out.println("Vendedor " + nome + " possui " + quantidadeVendas + " venda(s) registrada(s).");
    }
}

class Atendente extends Usuario {
    private double valorEmCaixa;

    public Atendente(String nome, String email, String senha) {
        super(nome, email, senha, false);
        this.valorEmCaixa = 0.0;
    }

    public double getValorEmCaixa() { return valorEmCaixa; }

    public void receberPagamento(double valor) {
        if (valor > 0) {
            this.valorEmCaixa += valor;
            System.out.println("Atendente " + nome + " recebeu R$ " + valor + ". Caixa atual: R$ " + valorEmCaixa);
        }
    }

    public void fecharCaixa() {
        System.out.println("Atendente " + nome + " fechou o caixa com o total de R$ " + valorEmCaixa);
        this.valorEmCaixa = 0.0;
    }
}