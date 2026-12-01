import java.util.List;

/*
  
 * Nesta aula, o professor explorou mais alguns conceitos sobre herança e polimorfismo.
 * Problema: Precisamos calcular a folha de pagamento de Gerentes e Vendedores.
 * Lógica: Evitar código duplicado (como if/else/else if) usando uma base comum (Employee), 
 * impedir cargos inválidos com cadeados (abstract/sealed) e deixar cada cargo calcular seu salário.

 */


// 1. SUPERCLASSE (A Base Comum)
// 'abstract' = proíbe criar um 'new Employee()' genérico sem cargo.
// 'sealed' + 'permits' = cria uma lista VIP; só Manager e Salesman podem herdar daqui.
sealed abstract class Employee permits Manager, Salesman {
    protected String code;
    protected String name;
    protected double salary;

    public Employee(String code, String name, double salary) {
        this.code = code;
        this.name = name;
        this.salary = salary;
    }

    public String getCode() { return code; }
    public String getName() { return name; }

    // Contrato obrigatório: todo filho DEVE ensinar como calcula seu salário final
    public abstract double getFullSalary();
}

// 2. SUBCLASSE GERENTE
// 'final' = encerra a herança aqui; ninguém pode criar subtipos de Gerente.
final class Manager extends Employee {
    private String login;
    private double commission;

    public Manager(String code, String name, double salary, String login, double commission) {
        super(code, name, salary); // 'super' = envia os dados comuns para a mãe guardar
        this.login = login;
        this.commission = commission;
    }

    public String getLogin() { return login; }

    // '@Override' = adapta uma regra da mãe; pega o código dela via 'super' e adiciona "MG-"
    @Override
    public String getCode() {
        return "MG-" + super.getCode();
    }

    // Cumpre o contrato obrigatório da mãe: salário base + comissão fixa
    @Override
    public double getFullSalary() {
        return salary + commission;
    }
}

// 3. SUBCLASSE VENDEDOR
// 'non-sealed' = deixa a porta aberta caso no futuro existam subtipos de Vendedor.
non-sealed class Salesman extends Employee {
    private double soldValue;
    private double percentPerSold;

    public Salesman(String code, String name, double salary, double soldValue, double percentPerSold) {
        super(code, name, salary);
        this.soldValue = soldValue;
        this.percentPerSold = percentPerSold;
    }

    public double getPercentPerSold() { return percentPerSold; }

    // Versão 1 (Sobrescrita): cumpre o contrato da mãe calculando comissão sobre vendas
    @Override
    public double getFullSalary() {
        return salary + ((soldValue * percentPerSold) / 100.0);
    }

    // Versão 2 (Sobrecarga / Overload): mesmo nome, mas recebe um bônus extra nos parênteses
    public double getFullSalary(double extra) {
        return getFullSalary() + extra; // Reutiliza o cálculo padrão acima e soma o extra
    }
}

// 4. PORTA DE ENTRADA DO PROGRAMA (MAIN)
public class Main {
    public static void main(String[] args) {
        // Polimorfismo: colocamos Gerente e Vendedor dentro de uma mesma lista de 'Employee'
        List<Employee> funcionarios = List.of(
            new Manager("101", "João", 5000.0, "joao.admin", 1200.0),
            new Salesman("202", "Lucas", 2500.0, 20000.0, 10.0)
        );

        for (Employee emp : funcionarios) {
            // O Java chama automaticamente o getCode() e getFullSalary() do cargo real na memória
            System.out.println("Nome: " + emp.getName() + " | Código: " + emp.getCode());
            System.out.println("Salário Padrão: R$ " + emp.getFullSalary());

            // Triagem moderna (Java 21): descobre o cargo real para acessar dados exclusivos
            switch (emp) {
                case Manager m -> System.out.println("Acesso exclusivo (Login): " + m.getLogin());
                case Salesman s -> System.out.println("Com bônus extra (Overload): R$ " + s.getFullSalary(300.0));
            }
            System.out.println("---");
        }
    }
}