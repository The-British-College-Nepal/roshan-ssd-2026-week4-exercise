
package exceptions;

/**
 * Processes arrays using defensive programming.
 *
 * @author Roshan Rokaya
 */
public class ArrayProcessor {

    /**
     * Returns the length of an array.
     *
     * @param a the array to check
     * @return 0 if the array is null,
     *         otherwise the actual array length
     */
    public int getArrayLength(Object[] a) {

        if (a == null) {
            return 0;
        }

        return a.length;
    }
}
