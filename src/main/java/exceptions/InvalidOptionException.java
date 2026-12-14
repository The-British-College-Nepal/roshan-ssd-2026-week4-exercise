
package exceptions;

/**
 * Custom exception for invalid menu options.
 *
 * @author Sudan Pudasaini
 */
public class InvalidOptionException extends Exception {

    /**
     * Default constructor.
     */
    public InvalidOptionException() {
        super();
    }

    /**
     * Constructor with an error message.
     *
     * @param message the exception message
     */
    public InvalidOptionException(String message) {
        super(message);
    }

    /**
     * Constructor with a message and original cause.
     *
     * @param message the exception message
     * @param cause the original cause
     */
    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}
