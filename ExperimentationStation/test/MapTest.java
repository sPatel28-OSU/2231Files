import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.map.Map;
import components.map.Map.Pair;

/**
 * JUnit test fixture for {@code Map<String, String>}'s constructor and kernel
 * methods.
 *
 * @author Put your name here
 *
 */
public abstract class MapTest {

    /**
     * Invokes the appropriate {@code Map} constructor for the implementation
     * under test and returns the result.
     *
     * @return the new map
     * @ensures constructorTest = {}
     */
    protected abstract Map<String, String> constructorTest();

    /**
     * Invokes the appropriate {@code Map} constructor for the reference
     * implementation and returns the result.
     *
     * @return the new map
     * @ensures constructorRef = {}
     */
    protected abstract Map<String, String> constructorRef();

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the implementation
     * under test type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsTest = [pairs in args]
     */
    private Map<String, String> createFromArgsTest(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorTest();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i])
                    : "" + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    /**
     *
     * Creates and returns a {@code Map<String, String>} of the reference
     * implementation type with the given entries.
     *
     * @param args
     *            the (key, value) pairs for the map
     * @return the constructed map
     * @requires <pre>
     * [args.length is even]  and
     * [the 'key' entries in args are unique]
     * </pre>
     * @ensures createFromArgsRef = [pairs in args]
     */
    private Map<String, String> createFromArgsRef(String... args) {
        assert args.length % 2 == 0 : "Violation of: args.length is even";
        Map<String, String> map = this.constructorRef();
        for (int i = 0; i < args.length; i += 2) {
            assert !map.hasKey(args[i])
                    : "" + "Violation of: the 'key' entries in args are unique";
            map.add(args[i], args[i + 1]);
        }
        return map;
    }

    // TODO - add test cases for constructor, add, remove, removeAny, value, hasKey, and size
    @Test
    public final void testConstructor() {
        /*
         * Set up variables
         */
        Map<String, String> s = this.constructorTest();
        Map<String, String> sExpected = this.constructorRef();
        /*
         * Call method under test
         */
        /*
         * Assert that values of variables match expectations
         */
        assertEquals(sExpected, s);
    }

    @Test
    public final void testAdd() {
        /*
         * Set up variables
         */
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef();
        /*
         * Call method under test
         */
        String testK1 = "1";
        String testK2 = "2";
        String testV1 = "Hello World";
        String testV2 = "Goodbye";

        s.add(testK1, testV1);
        s.add(testK2, testV2);
        sExpected.add(testK1, testV1);
        sExpected.add(testK2, testV2);

        /*
         * Assert that values of variables match expectations
         */
        assertEquals(sExpected, s);
    }

    @Test
    public final void testRemove() {
        /*
         * Set up variables
         */
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef();
        /*
         * Call method under test
         */
        String testK1 = "1";
        String testK2 = "2";
        String testV1 = "Hello World";
        String testV2 = "Goodbye";

        s.add(testK1, testV1);
        s.add(testK2, testV2);
        sExpected.add(testK1, testV1);
        sExpected.add(testK2, testV2);

        Pair<String, String> sT = s.remove(testK2);
        Pair<String, String> sR = sExpected.remove(testK2);

        /*
         * Assert that values of variables match expectations
         */
        assertEquals(sExpected, s);
        assertEquals(sT, sR);
    }

    @Test
    public final void testRemoveAny() {
        /*
         * Set up variables
         */
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef();
        /*
         * Call method under test
         */
        String testK1 = "1";
        String testK2 = "2";
        String testV1 = "Hello World";
        String testV2 = "Goodbye";

        s.add(testK1, testV1);
        s.add(testK2, testV2);
        sExpected.add(testK1, testV1);
        sExpected.add(testK2, testV2);

        Pair<String, String> sT = s.removeAny();
        assertEquals(sExpected.hasKey(sT.key()), true);
        sExpected.remove(sT.key());

        /*
         * Assert that values of variables match expectations
         */
        assertEquals(sExpected, s);
    }

    @Test
    public final void testValue() {
        /*
         * Set up variables
         */
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef();
        /*
         * Call method under test
         */
        String testK1 = "1";
        String testK2 = "2";
        String testV1 = "Hello World";
        String testV2 = "Goodbye";

        s.add(testK1, testV1);
        s.add(testK2, testV2);
        sExpected.add(testK1, testV1);
        sExpected.add(testK2, testV2);

        String sT = s.value(testK1);
        String sR = sExpected.value(testK1);

        /*
         * Assert that values of variables match expectations
         */
        assertEquals(sExpected, s);
        assertEquals(sT, sR);
    }

    @Test
    public final void testHasKey() {
        /*
         * Set up variables
         */
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef();
        /*
         * Call method under test
         */
        String testK1 = "1";
        String testK2 = "2";
        String testV1 = "Hello World";
        String testV2 = "Goodbye";

        s.add(testK1, testV1);
        s.add(testK2, testV2);
        sExpected.add(testK1, testV1);
        sExpected.add(testK2, testV2);

        assertEquals(s.hasKey(testK1), sExpected.hasKey(testK1));

        /*
         * Assert that values of variables match expectations
         */
        assertEquals(sExpected, s);
    }

    @Test
    public final void testSize() {
        /*
         * Set up variables
         */
        Map<String, String> s = this.createFromArgsTest();
        Map<String, String> sExpected = this.createFromArgsRef();
        /*
         * Call method under test
         */
        String testK1 = "1";
        String testK2 = "2";
        String testV1 = "Hello World";
        String testV2 = "Goodbye";

        s.add(testK1, testV1);
        s.add(testK2, testV2);
        sExpected.add(testK1, testV1);
        sExpected.add(testK2, testV2);

        int sT = s.size();
        int sR = sExpected.size();
        /*
         * Assert that values of variables match expectations
         */
        assertEquals(sExpected, s);
        assertEquals(sT, sR);
    }
}
