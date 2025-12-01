package survey;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Survey implements Serializable {
    private String title;
    private List<Question> questions = new ArrayList<>(List.of());

    public Survey(String title) {
        this.title = title;
    }

    public String getTitle() {
        return title;
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void makeQuestion() {
        String input = "";
        String prompt = "";

        while (!input.equalsIgnoreCase("7")) {
            System.out.println("1) Add a new T/F question");
            System.out.println("2) Add a new multiple-choice question");
            System.out.println("3) Add a new short answer question");
            System.out.println("4) Add a new essay question");
            System.out.println("5) Add a new date question");
            System.out.println("6) Add a new matching question");
            System.out.println("7) Return to previous menu");

            input = Input.get();

            if (input.equalsIgnoreCase("1")) {
                prompt = Input.ask("Enter the prompt for your True/False question:\n");
                addQuestion(new TrueFalse(prompt));
            } else if (input.equalsIgnoreCase("2")) {
                prompt = Input.ask("Enter the prompt for your multiple-choice question:\n");
                addQuestion(new MultipleChoice(prompt));
            } else if (input.equalsIgnoreCase("3")) {
                prompt = Input.ask("Enter the prompt for your Short Answer question:\n");
                addQuestion(new ShortAnswer(prompt));
            } else if (input.equalsIgnoreCase("4")) {
                prompt = Input.ask("Enter the prompt for your essay question:\n");
                addQuestion(new Essay(prompt));
            } else if (input.equalsIgnoreCase("5")) {
                prompt = Input.ask("Enter the prompt for your Date question:\n");
                addQuestion(new ValidDate(prompt));
            } else if (input.equalsIgnoreCase("6")) {
                prompt = Input.ask("Enter the prompt for your Matching question:\n: ");
                addQuestion(new Matching());
            }
        }

    }

    public void removeQuestion(Question question) {
        questions.remove(question);
    }

    public void modifySurvey() {
        //parse all question and ask the user if they want to modify each question
        for (int i = 0; i < questions.size(); i++) {
            modifyQuestion(questions.get(i));
        }
    }

    public void modifyQuestion(Question question) {
        question.display();
        String input = Input.ask("Do you wish to modify this question? \"yes\" or \"no\": ");
        System.out.println("");
        if (input.equalsIgnoreCase("yes")) {
            question.modify();
        } else if (!input.equalsIgnoreCase("no")) {
            modifyQuestion(question);
        }
    }

    public void displayQuestion(int index) {
        questions.get(index).display();
    }

    public void takeSurvey() {
        if (!questions.isEmpty()) {
            for (int i = 0; i < questions.size(); i++) {
                displayQuestion(i);
                answerQuestion(i);
            }
        } else { System.out.println("There are no questions."); }
    }

    public List<Question> getQuestions() {
        return questions;
    }

    public void answerQuestion(int index) {
        questions.get(index).makeAnswer();
    }

    public void displaySurvey() {
        System.out.println("Survey title: " + getTitle());
        for (int i = 0; i < questions.size(); i++) {
            questions.get(i).display();
            if (questions.get(i).getAnswer() != null) {
                questions.get(i).getAnswer().display();
                System.out.println("");
            } else {
                System.out.println("No Answer\n");
            }
        }
    }
}
