package survey;

public class Essay extends Question {

    public Essay(String prompt) {
        super(prompt);
    }

    @Override
    public void display() {
        System.out.println("Essay Question: " + getPrompt());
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
        this.answer = new Answer(input);
    }


}
