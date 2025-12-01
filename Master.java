package survey;
import java.io.*;

public class Master {

    public static void main(String[] args) {
        Survey currentSurvey = null;
        String input = "";

        while (!input.equals("7")) {
            System.out.println("Main menu Chose from the options below (type the number that matcher your choice:");
            System.out.println("1) Create new Survey");
            System.out.println("2) Display an existing Survey");
            System.out.println("3) Load an existing Survey");
            System.out.println("4) Save the current Survey");
            System.out.println("5) Take the current Survey");
            System.out.println("6) Modifying the current Survey");
            System.out.println("7) Quit");

            input = Input.get();

            if (input.equalsIgnoreCase("1")) {
                currentSurvey = createSurvey();
            } else if (input.equalsIgnoreCase("2")) {
                if (currentSurvey != null) {
                    System.out.println("Please select a survey before you are able to display it.");
                } else {
                    displaySurvey(currentSurvey);
                }
            } else if (input.equalsIgnoreCase("3")) {
                String choice = Input.ask("\n\"blank\", or \"completed\" survey: ");
                if (choice.equalsIgnoreCase("blank")) {
                    currentSurvey = readSurvey("data/blanks");
                } else if (choice.equalsIgnoreCase("complete")) {
                    currentSurvey = readSurvey("data/completed");
                }
            } else if (input.equalsIgnoreCase("4")) {
                if (currentSurvey != null) {
                    saveSurvey(currentSurvey);
                } else {
                    System.out.println("Please select a survey before you can save it.");
                }
            } else if (input.equalsIgnoreCase("5")) {
                if (currentSurvey != null) {
                    takeSurvey(currentSurvey);
                } else {
                    System.out.println("Please select a survey before you can complete it.");
                }
            } else if (input.equalsIgnoreCase("6")) {
                if (currentSurvey != null) {
                    modifySurvey(currentSurvey);
                } else {
                    System.out.println("Please select a survey before you can modify it.");
                }
            }
        }
    }

    private static void modifySurvey(Survey survey) {
        survey.modifySurvey();
    }

    private static void displaySurvey(Survey currentSurvey) {
        if (currentSurvey == null) {
            System.out.println("You must have a survey loaded in order to display it.");
        } else {
            currentSurvey.displaySurvey();
        }
    }

    public static Survey createSurvey() {
        String name = Input.ask("Name the Survey: ");
        Survey survey = new Survey(name);
        survey.makeQuestion();
        return survey;
    }

    public static Survey readSurvey(String folder) {
        File dir = new File(folder);

        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("Folder not found: " + folder);
            return null;
        }

        File[] files = dir.listFiles((d, name) -> name.endsWith(".ser"));

        if (files == null || files.length == 0) {
            System.out.println("No survey files found in " + folder);
            return null;
        }

        System.out.println("Available survey files:");
        for (int i = 0; i < files.length; i++) {
            System.out.println((i + 1) + ". " + files[i].getName());
        }

        int choice = -1;

        while (choice < 1 || choice > files.length) {
            System.out.print("Enter the number of the survey to load: ");
            String line = Input.get(); // use your Input class
            try {
                choice = Integer.parseInt(line);
                if (choice < 1 || choice > files.length) {
                    System.out.println("Please choose a valid number from the list.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }

        String selectedFile = files[choice - 1].getName();
        Survey survey = SurveyReader.deserializeObject(selectedFile, folder);
        return survey;
    }

    public static void saveSurvey(Survey survey) {
        String input = Input.ask("Name your file: ");
        SurveyWriter.serializeObject(survey, input, "data/blanks");
    }

    public static void takeSurvey(Survey survey) {
        survey.takeSurvey();
        String name = Input.ask("Name this attempt: ");
        SurveyWriter.serializeObject(survey, name,  "data/completed");
    }



}

