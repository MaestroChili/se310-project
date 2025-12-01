package survey;

import java.util.Scanner;

public class Input {

    private static final Scanner scanner = new Scanner(System.in);

    public static String get() {
        return scanner.nextLine();
    }

    public static String ask(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

}
