/*
 * Desafio de Projeto DIO — Padrões de Projeto (Design Patterns) em Java Puro
 *
 * Objetivo:
 * Demonstrar de forma simples, direta e executável os 3 padrões GoF abordados
 * na aula (Singleton, Strategy e Facade) em um cenário de processamento de pedido.
 *
 * Estrutura lógica:
 * - Parte A (Singleton): ConfiguracaoSistema mantém uma única instância com os
 *   dados globais da loja (evita múltiplas cópias em memória).
 * - Parte B (Strategy): A interface EstrategiaFrete define o contrato de cálculo,
 *   permitindo trocar a regra de frete (Padrão, Expresso ou Grátis) sem usar
 *   longas cadeias de if/else.
 * - Parte C (Facade): PedidoFacade oferece uma interface única e simples
 *   (processarPedido) que coordena o Singleton e a Strategy por baixo dos panos.
 */

public class DesafioPadroesProjeto {

    public static void main(String[] args) {
        PedidoFacade pedidoFacade = new PedidoFacade();

        pedidoFacade.processarPedido("Teclado Mecânico", 250.00, new FretePadrao());
        pedidoFacade.processarPedido("Monitor 24\"", 890.00, new FreteExpresso());
        pedidoFacade.processarPedido("Notebook", 3500.00, new FreteGratis());
    }
}

class ConfiguracaoSistema {
    private static ConfiguracaoSistema instancia;
    private final String nomeLoja;
    private final String moeda;

    private ConfiguracaoSistema() {
        this.nomeLoja = "Loja Tech DIO";
        this.moeda = "R$";
    }

    public static ConfiguracaoSistema getInstancia() {
        if (instancia == null) {
            instancia = new ConfiguracaoSistema();
        }
        return instancia;
    }

    public String getNomeLoja() {
        return nomeLoja;
    }

    public String getMoeda() {
        return moeda;
    }
}

interface EstrategiaFrete {
    String getTipo();
    double calcular(double valorPedido);
}

class FretePadrao implements EstrategiaFrete {
    @Override
    public String getTipo() {
        return "Padrão";
    }

    @Override
    public double calcular(double valorPedido) {
        return valorPedido * 0.05;
    }
}

class FreteExpresso implements EstrategiaFrete {
    @Override
    public String getTipo() {
        return "Expresso";
    }

    @Override
    public double calcular(double valorPedido) {
        return valorPedido * 0.12;
    }
}

class FreteGratis implements EstrategiaFrete {
    @Override
    public String getTipo() {
        return "Grátis";
    }

    @Override
    public double calcular(double valorPedido) {
        return 0.0;
    }
}

class PedidoFacade {
    public void processarPedido(String produto, double valorProduto, EstrategiaFrete estrategiaFrete) {
        ConfiguracaoSistema config = ConfiguracaoSistema.getInstancia();
        double valorFrete = estrategiaFrete.calcular(valorProduto);
        double total = valorProduto + valorFrete;

        System.out.printf("[%s] Produto: %s | Subtotal: %s %.2f | Frete (%s): %s %.2f | Total: %s %.2f%n",
                config.getNomeLoja(),
                produto,
                config.getMoeda(), valorProduto,
                estrategiaFrete.getTipo(),
                config.getMoeda(), valorFrete,
                config.getMoeda(), total);
    }
}
