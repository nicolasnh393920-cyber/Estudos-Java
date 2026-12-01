import java.util.List;

public class Mainpagamento {
    public static void main(String[] args) {
        List<Employee> funcionarios = List.of(
            new Manager("101", "João", 5000.0, "joao.admin", 1200.0),
            new Salesman("202", "Lucas", 2500.0, 20000.0, 10.0)
        );

        for (Employee emp : funcionarios) {
            System.out.println("Nome: " + emp.getName() + " | Código: " + emp.getCode());
            System.out.println("Salário Padrão: R$ " + emp.getFullSalary());

            switch (emp) {
                case Manager m -> System.out.println("Acesso exclusivo (Login): " + m.getLogin());
                case Salesman s -> System.out.println("Com bônus extra (Overload): R$ " + s.getFullSalary(300.0));
            }
            System.out.println("---");
        }
    }
}