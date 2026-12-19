/*
Aula: Annotations em Runtime e Reflection
SERIALIZADOR SIMPLES COM ANNOTATION CUSTOMIZADA

Considere:
Parte A - Criar uma Annotation customizada @SerializerType com @Retention(RetentionPolicy.RUNTIME) e @Target(ElementType.TYPE).
Parte B - Aplicar a annotation na classe PersonAnotada configurando prettify = true/false.
Parte C - Ler a annotation em tempo de execução via Reflection e serializar os campos do objeto.
*/

import java.lang.annotation.*;
import java.lang.reflect.Field;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface SerializerType {
    boolean prettify() default false;
}

@SerializerType(prettify = true)
class PersonAnotada {
    private long id = 1L;
    private String name = "Maria";
    private int age = 25;
}

public class MainAnnotations {
    public static void main(String[] args) throws IllegalAccessException {
        PersonAnotada person = new PersonAnotada();
        Class<?> clazz = person.getClass();

        if (clazz.isAnnotationPresent(SerializerType.class)) {
            SerializerType config = clazz.getAnnotation(SerializerType.class);
            StringBuilder json = new StringBuilder("{");
            if (config.prettify()) json.append("\n");

            Field[] fields = clazz.getDeclaredFields();
            for (int i = 0; i < fields.length; i++) {
                fields[i].setAccessible(true);
                if (config.prettify()) json.append("  ");
                json.append("\"").append(fields[i].getName()).append("\": \"").append(fields[i].get(person)).append("\"");
                if (i < fields.length - 1) json.append(",");
                if (config.prettify()) json.append("\n");
            }
            json.append("}");
            System.out.println(json);
        }
    }
}