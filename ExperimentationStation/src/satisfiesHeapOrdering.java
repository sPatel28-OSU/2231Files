import components.binarytree.BinaryTree;

public class satisfiesHeapOrdering {
    /**
     * Checks if the given {@code BinaryTree<Integer>} satisfies the heap
     * ordering property according to the <= relation.
     *
     * @param t
     *            the binary tree
     * @return true if the given tree satisfies the heap ordering property;
     *         false otherwise
     * @ensures <pre>
     * satisfiesHeapOrdering = [t satisfies the heap ordering property]
     * </pre>
     */
    private static boolean satisfiesHeapOrdering(BinaryTree<Integer> t) {
        BinaryTree<Integer> left = t.newInstance();
        BinaryTree<Integer> right = t.newInstance();
        boolean isT = true;

        if (t.size() != 0) {
            int root = t.disassemble(left, right);

            isT = satisfiesHeapOrdering(left) && satisfiesHeapOrdering(right);

            if (root > left.root() || root > right.root()) {
                isT = false;
            }
        }

        return isT;
    }
}
