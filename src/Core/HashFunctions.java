/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Core;

/**
 * The {@code HashFunctions} class provides a collection of static hashing
 * algorithms commonly used in hash table implementations.
 * <p>
 * Each function offers a different strategy for mapping keys to hash values,
 * including the modulo method, mid-square method, folding, and truncation.
 * These algorithms are designed for educational and experimental purposes,
 * illustrating the behavior and characteristics of various hashing techniques.
 * </p>
 *
 * <p>
 * The class also includes auxiliary private methods for prime checking and
 * nearest-prime computation, used to improve the distribution of hash values in
 * certain functions (e.g., the modulo-based hash).
 * </p>
 *
 * <h2>Available Hashing Methods</h2>
 * <ul>
 * <li><b>Modulo Function:</b> {@link #moduloFunction(int, int)} — uses the
 * remainder of division by the nearest prime.</li>
 * <li><b>Quadratic Function:</b> {@link #quadraticFunction(int)} — uses the
 * mid-square method to extract central digits.</li>
 * <li><b>Folding Function:</b> {@link #foldingFunction(int, boolean)} — splits
 * the key and combines its parts by addition or multiplication.</li>
 * <li><b>Truncation Function:</b> {@link #truncateFunction(int)} — concatenates
 * digits at odd indices to form a reduced hash value.</li>
 * </ul>
 *
 * <p>
 * This class is not meant to be instantiated; all methods are static and may be
 * used directly via {@code HashFunctions.methodName(...)}.
 * </p>
 *
 * @author Rashid
 */
public class HashFunctions {

    /**
     * Computes the hash value using the modulo function with the nearest prime.
     * <p>
     * The divisor is chosen as the nearest prime to {@code m} in order to
     * reduce collisions and achieve a more uniform key distribution.</p>
     *
     * @param key the key to be hashed
     * @param n the base number (usually the table size)
     * @return the hash value {@code h(k) = k mod p}, where {@code p} is the
     * nearest prime to {@code n}
     */
    public static int moduloFunction(int key, int n) {
        int p = nearestPrime(n);
        System.out.println("dir = " + key + " % " + p + " = " + key % p + ".");
        return key % p;
    }

    /**
     * Computes a hash value using the square method. The function squares the
     * key, extracts the middle digits, and returns them as the hash value.
     *
     * @param key the key to hash
     * @return the hash value obtained from the middle digits of key²
     */
    public static int quadraticFunction(int key) {
        int squared = key * key;
        String s = Integer.toString(squared);
        int len = s.length();
        int start, end;
        if (len % 2 == 0) {
            start = len / 2 - 1;
            end = len / 2 + 1;
        } else {
            start = len / 2 - 1;
            end = len / 2 + 2;
        }

        if (start < 0) {
            start = 0;
        }
        if (end > len) {
            end = len;
        }

        String middle = s.substring(start, end);
        int CD = Integer.parseInt(middle);

        System.out.println("central_digits(" + key + "²) = central_digits(" + squared + ") → " + middle + ".");
        return CD;
    }

    /**
     * Applies the Folding Method (also known as the Folding Function) to
     * compute a reduced hash-like value from a numeric key.
     * <p>
     * The method splits the key into two parts (as evenly as possible), then
     * either adds or multiplies them depending on the {@code adding} flag.
     * Finally, it removes the most significant digit of the resulting number to
     * reduce its size. This function automatically handles keys with odd or
     * single-digit lengths without throwing exceptions.
     * </p>
     *
     * <p>
     * <b>Example:</b></p>
     * <pre>
     * key = 7259, adding = true
     * 7259 = 72 || 59
     * digits_less(72 + 59) = digits_less(131) = 31
     * </pre>
     *
     * @param key the numeric key to process
     * @param adding if {@code true}, the two parts are added; if {@code false},
     * they are multiplied
     * @return the reduced result after applying the folding operation
     */
    public static int foldingFunction(int key, boolean adding) {
        String keyStr = Integer.toString(Math.abs(key));

        if (keyStr.length() < 2) {
            System.out.println(key + " has only one digit → returned directly.");
            return key;
        }

        int n = keyStr.length() / 2;

        String part1Str = keyStr.substring(0, n);
        String part2Str = keyStr.substring(n);

        if (part1Str.isEmpty()) {
            part1Str = "0";
        }
        if (part2Str.isEmpty()) {
            part2Str = "0";
        }

        int part1 = Integer.parseInt(part1Str);
        int part2 = Integer.parseInt(part2Str);

        System.out.println(key + " = " + part1 + "||" + part2);

        int result = adding ? (part1 + part2) : (part1 * part2);
        String resultStr = Integer.toString(result);

        int output = (resultStr.length() > 1)
                ? Integer.parseInt(resultStr.substring(1))
                : result;

        System.out.println("digits_less(" + part1
                + (adding ? " + " : " * ")
                + part2 + ") = digits_less("
                + result + ") = " + output + ".");

        return output;
    }

    /**
     * Applies the Truncation Method (Truncate Function) to derive a compact
     * value from a numeric key.
     * <p>
     * This method selects every second digit (those at odd indices) from the
     * key and concatenates them to form a smaller number. The resulting value
     * can be used as a hash address or intermediate hash value.
     * </p>
     *
     * <p>
     * For example, with {@code key = 725934}, the function extracts digits at
     * positions 1, 3, 5:</p>
     * <pre>
     * join_digits(2, 9, 4) = 294
     * </pre>
     *
     * @param key the numeric key to be truncated
     * @return an integer composed of every second digit from the original key
     */
    public static int truncateFunction(int key) {
        char[] cKey = Integer.toString(key).toCharArray();
        StringBuilder string = new StringBuilder();
        for (int i = 0; i < cKey.length; i++) {
            if (i % 2 == 1) {
                string.append(cKey[i]);
            }
        }
        System.out.print("join_digits(");
        for (int i = 0; i < cKey.length - 1; i++) {
            if (i % 2 == 1) {
                System.out.print(cKey[i] + ", ");
            }
        }
        System.out.println(cKey[cKey.length - 1] + ") = " + string.toString() + ".");
        return Integer.parseInt(string.toString());
    }

    /**
     * Checks whether a given number is prime.
     *
     * @param n the number to check
     * @return {@code true} if {@code n} is prime; {@code false} otherwise
     */
    private static boolean isPrime(int n) {
        if (n <= 1) {
            return false;
        }
        if (n <= 3) {
            return true;
        }
        if (n % 2 == 0 || n % 3 == 0) {
            return false;
        }
        for (int i = 5; i * i <= n; i += 6) {
            if (n % i == 0 || n % (i + 2) == 0) {
                return false;
            }
        }
        return true;
    }

    /**
     * Finds the nearest prime number (below) to the given value.
     * <p>
     *
     * @param m the reference number
     * @return the nearest prime number to {@code m}
     */
    private static int nearestPrime(int m) {
        while (!isPrime(m)) {
            m--;
        }
        return m;
    }
}
