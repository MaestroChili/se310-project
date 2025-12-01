package survey;
import java.io.*;

public class SurveyWriter {

    public static void serializeObject(Survey survey, String fileName, String folder) {

        // Build a path inside the project
        File dir = new File(folder);
        dir.mkdirs(); // create folder if it doesn't exist

        File file = new File(dir, fileName + ".ser");

        try (ObjectOutputStream out =
                     new ObjectOutputStream(new FileOutputStream(file))) {

            out.writeObject(survey);
            out.flush();
            System.out.println("Serialized to: " + file.getAbsolutePath());

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

}
