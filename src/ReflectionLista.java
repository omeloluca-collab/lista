import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.List;

public class ReflectionLista {
    public static void main(String[] args) {
        try {
            // Classe concreta da lista que será instanciada via reflection
            Class<?> classeLista = Class.forName("java.util.ArrayList");

            // Instanciando a lista via reflection
            Constructor<?> construtor = classeLista.getDeclaredConstructor();
            Object lista = construtor.newInstance();

            // Obtendo o método add(Object)
            Method metodoAdd = classeLista.getMethod("add", Object.class);

            // Adicionando objetos na lista via reflection
            metodoAdd.invoke(lista, "Anderson");
            metodoAdd.invoke(lista, "Luca");
            metodoAdd.invoke(lista, 123);
            metodoAdd.invoke(lista, true);

            // Obtendo os métodos size() e get(int)
            Method metodoSize = classeLista.getMethod("size");
            Method metodoGet = classeLista.getMethod("get", int.class);

            // Iterando na lista via reflection
            int tamanho = (int) metodoSize.invoke(lista);

            System.out.println("Valores da lista:");
            for (int i = 0; i < tamanho; i++) {
                Object valor = metodoGet.invoke(lista, i);
                System.out.println("Elemento " + i + ": " + valor);
            }

        } catch (Exception e) {
            System.out.println("Erro ao manipular a lista via reflection: " + e.getMessage());
            e.printStackTrace();
        }
    }
}