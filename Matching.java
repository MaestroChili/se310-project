package survey;

import java.util.ArrayList;
import java.util.List;

public class Matching extends Question{

    private List<String> keys = new ArrayList<>(List.of());
    private List<String> values = new ArrayList<>(List.of());

    public Matching() {
        super("Match the options below");

        System.out.println("Begin entering keys and values, each iteration will be displayed on the same line.");
        String input = "";
        while (!input.equalsIgnoreCase("no")) {
            input = Input.ask("Enter right side: ");
            keys.add(input);
            input = Input.ask("Enter left side: ");
            values.add(input);
            input = Input.ask("Do you want to add another? ");
        }

    }

    @Override
    public void display() {
        System.out.println("Matching Question:");
        for (int i = 0; i < keys.size(); i++) {
            char letter = (char) ('A' + i);
            System.out.println(String.format("%-20s  %s", letter + ": " + keys.get(i), (i+1) + ": " + values.get(i)));
        }
    }

    @Override
    public void modify() {
        for (int i = 0; i < keys.size(); i++) {
            System.out.println("Do you wish to modify this entry: ");
            System.out.println(keys.get(i) + "               " + values.get(i));
            String input = Input.get();

            if (input.equalsIgnoreCase("yes")) {
                System.out.println("Enter right side: ");
                keys.set(i, Input.get());
                System.out.println("Enter left side: ");
                values.set(i, Input.get());
            }
        }

    }

    @Override
    public void makeAnswer() {
        List<String> matches = new ArrayList<>();
        List<Integer> usedNumbers = new ArrayList<>();

        int max = values.size();  // The numeric range (1..size)

        for (int i = 0; i < keys.size(); i++) {

            char letter = (char) ('A' + i);

            while (true) {
                System.out.print("Answer " + letter + " (1-" + max + "): ");
                String input = Input.get().trim();

                // Check if number
                int num;
                try {
                    num = Integer.parseInt(input);
                } catch (NumberFormatException e) {
                    System.out.println("Please enter a number only.");
                    continue;
                }

                // Check range
                if (num < 1 || num > max) {
                    System.out.println("Number must be between 1 and " + max + ".");
                    continue;
                }

                // Check duplicates
                if (usedNumbers.contains(num)) {
                    System.out.println("This number was already used. Choose another.");
                    continue;
                }

                // Valid
                usedNumbers.add(num);
                matches.add(letter + " " + num);
                break;
            }
        }

        this.answer = new Answer(String.join(", ", matches));
    }

}
