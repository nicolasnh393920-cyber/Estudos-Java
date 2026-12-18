import java.math.BigDecimal;
import java.util.Optional;

enum StatusPedido { PENDENTE, PAGO, CANCELADO }

public class MainUtilidades {
    public static void main(String[] args) {
        StringBuilder sb = new StringBuilder("Olá, ");
        sb.append("Java!");
        System.out.println(sb.toString());

        BigDecimal preco = new BigDecimal("19.90");
        BigDecimal total = preco.multiply(new BigDecimal("3"));
        System.out.println("Total financeiro exato: R$ " + total);

        StatusPedido status = StatusPedido.PAGO;
        System.out.println("Status: " + status);

        Optional<String> email = Optional.ofNullable(null);
        System.out.println("E-mail: " + email.orElse("nao-informado@email.com"));
    }
}