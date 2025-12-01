package survey;

import java.util.ArrayList;
import java.util.List;

public class MultipleChoice extends Question {

    private List<String> choices = new ArrayList<>();
    private int maxSelections = 1;

    public MultipleChoice(String prompt) {
        super(prompt);

        int numOptions = Integer.parseInt(Input.ask("How many options should this question have? "));

        for (int i = 0; i < numOptions; i++) {
            char letter = (char) ('A' + i);
            String option = Input.ask("Option " + letter + ": ");
            choices.add(option);
        }

        maxSelections = Integer.parseInt(
                Input.ask("How many selections can the user make? (1 for single choice): ")
        );
    }

    @Override
    public void display() {
        System.out.println("Multiple Choice Question:");
        System.out.println(this.getPrompt());
        System.out.println("You may select " + maxSelections + " option(s).");

        for (int i = 0; i < choices.size(); i++) {
            char letter = (char) ('A' + i);
            System.out.println(letter + ") " + choices.get(i));
        }
    }

    @Override
    public void modify() {
        for (int i = 0; i < choices.size(); i++) {
            char letter = (char) ('A' + i);
            System.out.println(letter + ") " + choices.get(i));

            String edit = Input.ask("Edit this option? (yes/no): ");
            if (edit.equalsIgnoreCase("yes")) {
                String newOption = Input.ask("New option: ");
                choices.set(i, newOption);
            }
        }

        String changeSelections = Input.ask("Change number of allowed selections? (yes/no): ");
        if (changeSelections.equalsIgnoreCase("yes")) {
            maxSelections = Integer.parseInt(
                    Input.ask("New number of selections: ")
            );
        }
    }

    @Override
    public void makeAnswer() {
        System.out.println("You must choose " + maxSelections + " option(s).");

        List<String> selected = new ArrayList<>();

        for (int n = 1; n <= maxSelections; n++) {

            while (true) {
                String input = Input.ask("Answer " + n + ": ").trim().toUpperCase();

                // Must be ONE letter
                if (input.length() != 1) {
                    System.out.println("Please enter a single letter (A, B, C, ...).");
                    continue;
                }

                char c = input.charAt(0);
                int index = c - 'A';

                // Validate letter within range
                if (index < 0 || index >= choices.size()) {
                    System.out.println("Invalid option. Choose a letter between A and " +
                            (char)('A' + choices.size() - 1) + ".");
                    continue;
                }

                // Prevent duplicates
                if (selected.contains(input)) {
                    System.out.println("You already selected '" + input + "'. Choose a different option.");
                    continue;
                }

                // Valid
                selected.add(input);
                break;
            }
        }

        // Store answers like "A C D"
        this.answer = new Answer(String.join(" ", selected));
    }
}
