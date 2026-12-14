package exceptions;

/**
 * Handles menu options and validates user input.
 *
 * @author Roshan Rokaya
 */
public class Menu {

    /**
     * Displays a selected menu option.
     *
     * @param option the selected menu option
     * @throws InvalidOptionException if the option is outside 1 to 3
     */
    public void displayMenuOption(int option)
            throws InvalidOptionException {

        if (option < 1 || option > 3) {
            throw new InvalidOptionException(
                    "The option must be between 1 and 3"
            );
        }

        System.out.println("Menu option " + option + " selected");
    }

    /**
     * Validates and processes a string menu option.
     *
     * @param input the user's input
     * @throws InvalidOptionException if the input is invalid
     */
    public void selectOption(String input)
            throws InvalidOptionException {

        if (input == null || input.trim().isEmpty()) {
            throw new InvalidOptionException(
                    "Please enter a valid numeric option"
            );
        }

        try {
            int option = Integer.parseInt(input.trim());

            displayMenuOption(option);

        } catch (NumberFormatException e) {

            throw new InvalidOptionException(
                    "Please enter a valid numeric option", e
            );
        }
    }
}
