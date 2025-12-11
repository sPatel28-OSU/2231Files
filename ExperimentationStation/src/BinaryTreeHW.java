import components.binarytree.BinaryTree;

/*
 * Class.
 * @author Siddh Patel
 */
public final class BinaryTreeHW {
    /**
     * Returns the {@code String} prefix representation of the given
     * {@code BinaryTree<T>}.
     *
     * @param <T>
     *            the type of the {@code BinaryTree} node labels
     * @param t
     *            the {@code BinaryTree} to convert to a {@code String}
     * @return the prefix representation of {@code t}
     * @ensures treeToString = [the String prefix representation of t]
     */
    public static <T> String treeToString(BinaryTree<T> t) {
        BinaryTree<T> r = t.newInstance();
        BinaryTree<T> s = t.newInstance();
        String str = "";

        str += "(";
        if (t.size() > 0) {
            T k = t.disassemble(r, s);
            String s1 = treeToString(r);
            String s2 = treeToString(s);
            t.assemble(k, r, s);
            str = k.toString() + str + s1 + s2;

        }
        str += ")";

        return str;
    }

    /**
     * Returns a copy of the the given {@code BinaryTree}.
     *
     * @param t
     *            the {@code BinaryTree} to copy
     * @return a copy of the given {@code BinaryTree}
     * @ensures copy = t
     */
    public static BinaryTree<Integer> copy(BinaryTree<Integer> t) {
        BinaryTree<Integer> r = t.newInstance();
        BinaryTree<Integer> s = t.newInstance();
        BinaryTree<Integer> ans = t.newInstance();
        BinaryTree<Integer> t1 = t.newInstance();
        BinaryTree<Integer> t2 = t.newInstance();

        if (t.size() > 0) {
            int k = t.disassemble(r, s);
            t1 = copy(r);
            t2 = copy(s);
            t.assemble(k, r, s);

            ans.assemble(k, t1, t2);

        }

        return ans;
    }

}
