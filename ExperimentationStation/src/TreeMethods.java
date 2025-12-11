import java.util.Iterator;

import components.sequence.Sequence;
import components.tree.Tree;

/**
 * Method.
 */
public class TreeMethods {
    /**
     * Returns the size of the given {@code Tree<T>}.
     *
     * @param <T>
     *            the type of the {@code Tree} node labels
     * @param t
     *            the {@code Tree} whose size to return
     * @return the size of the given {@code Tree}
     * @ensures size = |t|
     */
    public static <T> int size(Tree<T> t) {
        Sequence<Tree<T>> treeS = t.newSequenceOfTree();
        int size = 0;

        /*
         * Recursive Solution
         */

//        if (t.root() != null) {
//            T k = t.disassemble(treeS);
//            size++;
//            int sLen = treeS.length();
//            for (int i = 0; i < sLen; i++) {
//                Tree<T> temp = treeS.remove(i);
//                size += size(temp);
//                treeS.add(i, temp);
//            }
//            t.assemble(k, treeS);
//        }

        /*
         * Iterative Solution
         */
        Iterator<T> iT = t.iterator();
        while (iT.hasNext()) {
            iT.next();
            size++;
        }

        return size;
    }

    /**
     * Returns the height of the given {@code Tree<T>}.
     *
     * @param <T>
     *            the type of the {@code Tree} node labels
     * @param t
     *            the {@code Tree} whose height to return
     * @return the height of the given {@code Tree}
     * @ensures height = ht(t)
     */
    public static <T> int height(Tree<T> t) {
        Sequence<Tree<T>> treeS = t.newSequenceOfTree();
        int count = 0;
        if (t.size() != 0) {
            T k = t.disassemble(treeS);
            count++;
            int sLen = treeS.length();
            for (int i = 0; i < sLen; i++) {
                Tree<T> temp = treeS.remove(i);
                int tempH = height(temp);
                if (tempH > count) {
                    count = tempH;
                }
                treeS.add(i, temp);
            }
            count++;
            t.assemble(k, treeS);

        }

        return count;
    }

    /**
     * Returns the largest integer in the given {@code Tree<Integer>}.
     *
     * @param t
     *            the {@code Tree<Integer>} whose largest integer to return
     * @return the largest integer in the given {@code Tree<Integer>}
     * @requires |t| > 0
     * @ensures <pre>
     * max is in labels(t)  and
     * for all i: integer where (i is in labels(t)) (i <= max)
     * </pre>
     */
    public static int max(Tree<Integer> t) {
        Sequence<Tree<Integer>> treeS = t.newSequenceOfTree();
        int max = t.root();
        if (t.size() > 1) {
            max = t.disassemble(treeS);

            int sLen = treeS.length();
            for (int i = 0; i < sLen; i++) {
                Tree<Integer> temp = treeS.remove(i);
                int newM = max(temp);
                treeS.add(i, temp);
                if (newM > max) {
                    max = newM;
                }
            }
            t.assemble(max, treeS);
        }

        return max;
    }
}
