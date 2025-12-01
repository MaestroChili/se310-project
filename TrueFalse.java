package survey;

public class TrueFalse extends Question {
    public TrueFalse(String prompt) {
        super(prompt);
    }

    @Override
    public void display() {
        System.out.println("True or False Question: " + getPrompt());
        System.out.println("(Answer with \"true\" or \"false\" only)");
    }

    @Override
    public void modify() {
        String input = Input.ask("Enter new prompt: ");
        if ((input != null) && !input.trim().isEmpty()) {
            setPrompt(input);
        } else {
            modify();
        }
    }

    @Override
    public void makeAnswer() {
        String input = Input.ask("Answer: ");

        if (input.equals("true") || input.equals("false")) {
            this.answer = new Answer(input);
        } else {
            makeAnswer();
        }
    }
}
