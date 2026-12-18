import java.util.List;

class Caixa<T> {
    private T conteudo;
    public void guardar(T item) { this.conteudo = item; }
    public T abrir() { return conteudo; }
}

public class MainStreamsGenerics {
    public static void main(String[] args) {
        List<Integer> numeros = List.of(1, 2, 3, 4, 5, 6);
        List<Integer> paresDobrados = numeros.stream()
            .filter(n -> n % 2 == 0)
            .map(n -> n * 2)
            .toList();
        System.out.println("Streams (pares * 2): " + paresDobrados);

        Caixa<String> caixaTexto = new Caixa<>();
        caixaTexto.guardar("Documento Secreto");
        System.out.println("Generics: " + caixaTexto.abrir());
    }
}