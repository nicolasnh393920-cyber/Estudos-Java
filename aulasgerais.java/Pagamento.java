/*

Nesta aula o professor se aprofundou e explorou outras situações envolvendo Herança e Polimorfismo, em Java
Exemplo real: FOLHA DE PAGAMENTO CORPORATIVA (EMPLOYEE, MANAGER E SALESMAN)

Considere:
Parte A - Criar uma superclasse abstrata e selada (Employee) que centraliza os dados comuns de qualquer funcionário e define o contrato de cálculo salarial.
Parte B - Criar as subclasses especializadas (Manager e Salesman) herdando a estrutura base, aplicando sobrescrita (@Override) e sobrecarga (Overload).
Parte C - Processar uma lista polimórfica de funcionários na classe Mainpagamento, utilizando Pattern Matching no switch (Java 21) para acessar dados exclusivos de cada cargo.

REGRAS E CONCEITOS APLICADOS:
// Employee é 'abstract' (proíbe instanciar funcionário genérico) e 'sealed' (restringe a herança apenas para Manager e Salesman).
// Manager é 'final' (encerra a hierarquia), sobrescreve getCode() usando 'super' para adicionar o prefixo "MG-" e soma comissão fixa ao salário.
// Salesman é 'non-sealed' (permite futuras extensões), calcula comissão percentual sobre vendas e possui sobrecarga em getFullSalary(double extra).

*/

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

    public abstract double getFullSalary();
}

final class Manager extends Employee {
    private String login;
    private double commission;

    public Manager(String code, String name, double salary, String login, double commission) {
        super(code, name, salary);
        this.login = login;
        this.commission = commission;
    }

    public String getLogin() { return login; }

    @Override
    public String getCode() {
        return "MG-" + super.getCode();
    }

    @Override
    public double getFullSalary() {
        return salary + commission;
    }
}

non-sealed class Salesman extends Employee {
    private double soldValue;
    private double percentPerSold;

    public Salesman(String code, String name, double salary, double soldValue, double percentPerSold) {
        super(code, name, salary);
        this.soldValue = soldValue;
        this.percentPerSold = percentPerSold;
    }

    public double getPercentPerSold() { return percentPerSold; }

    @Override
    public double getFullSalary() {
        return salary + ((soldValue * percentPerSold) / 100.0);
    }

    public double getFullSalary(double extra) {
        return getFullSalary() + extra;
    }
}