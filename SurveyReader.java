package survey;
import java.io.*;

public class SurveyReader {
    public static <T> T deserializeObject(String fileName, String path) {

        // Build full file path inside project
        File file = new File(path, fileName);

        if (!file.exists()) {
            System.out.println("File not found: " + file.getAbsolutePath());
            return null;
        }

        try (ObjectInputStream in =
                     new ObjectInputStream(new FileInputStream(file))) {

            return (T) in.readObject();

        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
            return null;
        }
    }

}
