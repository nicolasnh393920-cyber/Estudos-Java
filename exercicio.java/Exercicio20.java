/*
Exercício 20
CÁLCULO DE ÁREA DE FIGURAS GEOMÉTRICAS (INTERFACES E RECORDS)

Considere:
Parte A - Criar uma interface FiguraGeometrica com o método calcularArea().
Parte B - Implementar Quadrado (lado), Retângulo (base e altura) e Círculo (raio).
Parte C - Calcular e exibir a área de cada figura de forma polimórfica.

LÓGICA APLICADA:
// A interface FiguraGeometrica padroniza o contrato calcularArea(), permitindo tratar formas diferentes dentro de uma mesma lista e delegar a fórmula matemática para cada implementação.
*/

import java.util.List;

interface FiguraGeometrica {
    double calcularArea();
}

record Quadrado(double lado) implements FiguraGeometrica {
    @Override
    public double calcularArea() {
        return lado * lado;
    }
}

record Retangulo(double base, double altura) implements FiguraGeometrica {
    @Override
    public double calcularArea() {
        return base * altura;
    }
}

record Circulo(double raio) implements FiguraGeometrica {
    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}

public class Exercicio20 {
    public static void main(String[] args) {
        List<FiguraGeometrica> figuras = List.of(
            new Quadrado(5.0),
            new Retangulo(4.0, 6.0),
            new Circulo(3.0)
        );

        for (FiguraGeometrica f : figuras) {
            System.out.printf("%s -> Área: %.2f%n",
                f.getClass().getSimpleName(), f.calcularArea());
        }
    }
}