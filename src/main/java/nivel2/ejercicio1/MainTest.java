package nivel2.ejercicio1;
import java.io.IOException;

public class MainTest {

public static void main(String[] args) throws IOException {

        Person person = new Person("David", "Toledo", 35);

        JsonSerializer serializer = new JsonSerializer();
        serializer.serialize(person);
    }
}