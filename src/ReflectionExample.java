import java.lang.reflect.Field;

public class ReflectionExample {

    public static void modificaTitlu(Carte carte,
                                     String titluNou)
            throws Exception {

        Field field =
                Carte.class.getDeclaredField("titlu");

        field.setAccessible(true);

        field.set(carte, titluNou);
    }
}