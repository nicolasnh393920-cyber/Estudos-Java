/*
Aula: Collections (List, Set, Map) e Wrappers
ESTRUTURAS DE DADOS EM JAVA

Considere:
Parte A - List (ArrayList): lista ordenada que aceita elementos duplicados.
Parte B - Set (HashSet): conjunto que bloqueia elementos duplicados automaticamente.
Parte C - Map (HashMap): dicionário Chave -> Valor para buscas rápidas por chave.
*/

import java.util.*;

public class MainCollections {
    public static void main(String[] args) {
        // 1. LIST (aceita repetidos, mantém ordem)
        List<String> nomes = new ArrayList<>();
        nomes.add("Ana");
        nomes.add("João");
        nomes.add("Ana");
        System.out.println("List: " + nomes);

        // 2. SET (remove duplicados automaticamente)
        Set<String> unicos = new HashSet<>(nomes);
        System.out.println("Set: " + unicos);

        // 3. MAP (Chave -> Valor) com Wrapper Integer
        Map<String, Integer> idades = new HashMap<>();
        idades.put("Ana", 22);
        idades.put("João", 30);
        System.out.println("Map: " + idades + " | Idade da Ana: " + idades.get("Ana"));
    }
}