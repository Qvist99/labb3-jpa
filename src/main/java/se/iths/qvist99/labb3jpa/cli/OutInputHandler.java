package se.iths.qvist99.labb3jpa.cli;

import java.time.LocalDate;

public interface OutInputHandler {
    String promptString(String message);

    LocalDate promptLocalDate(String message);

    double promptDouble(String message);

    int promptInt(String message);

    void info(String message);

    String menu();
}
