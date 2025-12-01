package survey;

public class ValidDate extends Question {

    public ValidDate(String prompt) {
        super(prompt);
    }

    @Override
    public void display() {
        System.out.print(getPrompt());
    }

    @Override
    public void modify() {
    }

    @Override
    public void makeAnswer() {
        String input;
        String pattern = "^(0[1-9]|1[0-2])/([0-2][1-9]|3[01])/\\d{4}$";

        do {
            input = Input.ask("Answer (mm/dd/yyyy): ");
            if (!input.matches(pattern)) {
                System.out.println("Invalid format! Please use mm/dd/yyyy.");
            }
        } while (!input.matches(pattern));

        answer = new Answer(input);
    }

}
