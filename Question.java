package survey;
import java.io.Serializable;

public abstract class Question implements Serializable {
    private String prompt;
    protected Answer answer;

    public Question(String prompt) {
        this.prompt = prompt;
    }

    public void setPrompt(String prompt) {
        this.prompt = prompt;
    }

    public String getPrompt() {
        return prompt;
    }

    abstract public void display();

    abstract public void modify();

    abstract public void makeAnswer();

    public Answer getAnswer() {
        return this.answer;
    }

}
