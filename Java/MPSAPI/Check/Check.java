/*
 * Packages
 * */
package MPSAPI.Check;

/*
 * Class
 * Provides static methods to check numeric values and throw exceptions
 * if the values are not valid.
 * */
public class Check {

    /*
     * Method
     * Checks that the given value is positive (> 0).
     * Throws IllegalArgumentException with a descriptive message if not.
     *
     * @param value The numeric value to check.
     * @param name  The name of the variable, used in the error message.
     * */
    public static void pos(float value, String name) {
        if (value <= 0)
            throw new IllegalArgumentException(name + " must be > 0, got: " + value);
    }

    /*
     * Method
     * Checks that the given value is within the range (min, max].
     * Throws IllegalArgumentException with a descriptive message if not.
     *
     * @param value The numeric value to check.
     * @param min   The lower bound (exclusive).
     * @param max   The upper bound (inclusive).
     * @param name  The name of the variable, used in the error message.
     * */
    public static void range(float value, float min, float max, String name) {
        if (value <= min || value > max)
            throw new IllegalArgumentException(
                    name + " must be in ]" + min + ", " + max + "], got: " + value);
    }

    /*
     * Method
     * Checks that the given value is strictly below a maximum.
     * Throws IllegalArgumentException if value >= max.
     *
     * @param value The numeric value to check.
     * @param max   The upper bound (exclusive).
     * @param name  The name of the variable, used in the error message.
     * */
    public static void below(float value, float max, String name) {
        if (value >= max)
            throw new IllegalArgumentException(name + " must be < " + max + ", got: " + value);
    }

    /*
     * Method
     * Checks that the given value is positive and strictly below a maximum.
     *
     * @param value The numeric value to check.
     * @param max   The upper bound (exclusive).
     * @param name  The name of the variable, used in the error message.
     * */
    public static void posBelow(float value, float max, String name) {
        pos(value, name);
        below(value, max, name);
    }
}