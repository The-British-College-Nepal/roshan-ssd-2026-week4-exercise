
package exceptions;

/**
 * Processes arrays and provides information about them.
 *
 * @author Roshan Rokaya
 */
public class ArrayProcessor {

    /**
     * Returns the length of the given array.
     *
     * @param a the array to check
     * @return the length of the array, or 0 if the array is null
     */
    public int getArrayLength(Object[] a) {

        if (a == null) {
            return 0;
        }

        return a.length;
    }
}
