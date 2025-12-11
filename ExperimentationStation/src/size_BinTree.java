import java.util.Iterator;

import components.binarytree.BinaryTree;
import components.binarytree.BinaryTree1;

/**
 * Class.
 *
 * @author
 */
final class size_BinTree {

    /**
     * Returns the size of the given {@code BinaryTree<T>}.
     *
     * @param <T>
     *            the type of the {@code BinaryTree} node labels
     * @param t
     *            the {@code BinaryTree} whose size to return
     * @return the size of the given {@code BinaryTree}
     * @ensures size = |t|
     */
    public static <T> int size(BinaryTree<T> t) {
        BinaryTree<T> r = new BinaryTree1<T>();
        BinaryTree<T> s = new BinaryTree1<T>();
        int count = 0;

        //Recursive Solution

//        if (t.height() != 0) {
//            count++;
//            T k = t.disassemble(r, s);
//            int num1 = size(r);
//            int num2 = size(s);
//            t.assemble(k, r, s);
//
//            count += num1 + num2;
//
//        }

        //Iterative Solution

        Iterator<T> iter = t.iterator();
        while (iter.hasNext()) {
            iter.next();
            count++;
        }

        return count;

    }
}
