package nivel2.ejercicio1;

public class MainTest {

    public static void main(String[] args) {

        Person person = new Person("David", "Toledo", 35);

        JsonSerializer serializer = new JsonSerializer();
        serializer.serialize(person);
    }
}