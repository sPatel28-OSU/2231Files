
public final class mod {
    /**
     * Computes {@code a} mod {@code b} as % should have been defined to work.
     *
     * @param a
     *            the number being reduced
     * @param b
     *            the modulus
     * @return the result of a mod b, which satisfies 0 <= {@code mod} < b
     * @requires b > 0
     * @ensures <pre>
     * 0 <= mod  and  mod < b  and
     * there exists k: integer (a = k * b + mod)
     * </pre>
     */
    private static int mod(int a, int b) {
        assert b > 0 : "Violation of: b > 0";

        int rem = a % b;

        if (rem < 0) {
            if (rem != 0) {
                rem = b + rem;
            }
        }

        // This line added just to make the component compilable.
        return rem;
    }

    public static void main(String[] args) {
        int a = -9;
        int b = 3;

        int k = mod(a, b);
        System.out.println(k);
    }
}
