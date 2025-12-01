package survey;

public class ShortAnswer extends Essay {
    private final int WORD_LIMIT = 150;

    public ShortAnswer(String prompt) {
        super(prompt);
    }

    @Override
    public void display() {
        System.out.println("Short Answer Question: " + getPrompt());
    }

    @Override
    public void makeAnswer() {
        String input = Input.ask("Answer: ");
        int count = input.trim().isEmpty() ? 0 : input.trim().split("\\s+").length;

        if (count > WORD_LIMIT) {
            makeAnswer();
        } else {
            this.answer = new Answer(input);
        }
    }

}
