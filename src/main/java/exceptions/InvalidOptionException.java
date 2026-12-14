
package exceptions;

/**
 * Custom checked exception thrown when an invalid
 * menu choice is submitted.
 *
 * @author Sudan Pudasaini
 */
public class InvalidOptionException extends Exception {

    /**
     * Default no-argument constructor.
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
     * Constructor with a message and nested cause.
     *
     * @param message the exception message
     * @param cause the original cause
     */
    public InvalidOptionException(String message, Throwable cause) {
        super(message, cause);
    }
}
