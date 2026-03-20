package nivel2.ejercicio1;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class JsonSerializer {

    public String toJson (Person person){

        StringBuilder json = new StringBuilder();
        json.append("{");
        json.append("\n");
        json.append("  \"name\": \"")
                .append(person.getName())
                .append("\",\n");
        json.append("  \"surname\": \"")
                .append(person.getSurname())
                .append("\",\n");
        json.append("  \"age\": ")
                .append(person.getAge())
                .append("\n");
        json.append("}");
        return json.toString();

    }

    public void serialize(Person person) throws IOException {


        Class<?> clazz = person.getClass();

        if (!clazz.isAnnotationPresent(SerializeToJson.class)) {
            return;
        }
        SerializeToJson annotation = clazz.getAnnotation(SerializeToJson.class);
        String directory = annotation.directory();

        String json = toJson(person);

        try {
            Path outputPath = Path.of(directory, clazz.getSimpleName() + ".json");
            Files.createDirectories(outputPath.getParent());
            Files.writeString(outputPath, json);
        } catch (IOException e) {
            throw new IOException("Error writing JSON file for class " + clazz.getSimpleName() + " in directory '" + directory + "'", e);
        }
    }
}
