package se.iths.qvist99.labb3jpa.cli;

import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

@Component
public class ConsoleOutInputHandler implements OutInputHandler {

    @Override
    public String promptString(String message) {
        return IO.readln(message);
    }

    @Override
    public LocalDate promptLocalDate(String message) {
        boolean isValid = false;
        LocalDate userValueToLocalDate = null;

        while (!isValid) {
            String userInput = promptString(message + " yyyy-mm-dd: ");
            try {
                userValueToLocalDate = LocalDate.parse(userInput.trim());
                isValid = true;
            } catch (DateTimeParseException e) {
                info("Invalid date provide a valid date, try again!");
            }
        }

        return userValueToLocalDate;
    }

    @Override
    public double promptDouble(String message) {
        boolean isValid = false;
        double userValueToDouble = 0;

        while (!isValid) {
            String userChoice = promptString(message);

            try {
                userValueToDouble = Double.parseDouble(userChoice);
                isValid = true;
            } catch (NumberFormatException e) {
                info("Invalid value. Try again!");
            }

        }

        return userValueToDouble;
    }

    @Override
    public int promptInt(String message) {
        boolean isValid = false;
        int userValueToInt = 0;

        while (!isValid) {
            String userChoice = promptString(message);

            try {
                userValueToInt = Integer.parseInt(userChoice);
                isValid = true;
            } catch (NumberFormatException e) {
                info("Invalid value. Try again!");
            }
        }
        return userValueToInt;
    }

    @Override
    public void info(String message) {
        IO.println(message);
    }

    @Override
    public String menu() {
        boolean isValid = false;
        String userChoice = null;

        while (!isValid) {
            userChoice = IO.readln("""
                    1. Create new person
                    2. Show all persons
                    3. Add task
                    4. Get person by id
                    5. Delete person
                    6. Exit
                    """
            );

            isValid = !userChoice.trim().isBlank();

            if (!isValid) {
                info("Value can't be empty, try again!\n");
            }
        }

        return userChoice;
    }
}

