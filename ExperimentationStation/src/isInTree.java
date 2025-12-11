import components.binarytree.BinaryTree;
import components.binarytree.BinaryTree1;

public final class isInTree {
    /**
     * Returns whether {@code x} is in {@code t}.
     *
     * @param <T>
     *            type of {@code BinaryTree} labels
     * @param t
     *            the {@code BinaryTree} to be searched
     * @param x
     *            the label to be searched for
     * @return true if t contains x, false otherwise
     * @requires IS_BST(t)
     * @ensures isInTree = (x is in labels(t))
     */
    public static <T extends Comparable<T>> boolean isInTree(BinaryTree<T> t, T x) {
        BinaryTree<T> r = new BinaryTree1<T>();
        BinaryTree<T> l = new BinaryTree1<T>();

        boolean isT = false;
        T k = t.disassemble(l, r);

        int i = t.root().compareTo(x);
        if (i == 0) {
            isT = true;
        } else if (i > 0) {
            isT = isInTree(r, x);
        } else {
            isT = isInTree(l, x);
        }
        t.assemble(k, l, r);

        return isT;

    }
}
