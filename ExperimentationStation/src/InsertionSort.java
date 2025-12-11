import java.util.Comparator;

import components.queue.Queue;

/**
 *
 * @param <T>
 */
public abstract class InsertionSort<T> implements Queue<T> {
    /**
     * Inserts the given {@code T} in the {@code Queue<T>} sorted according to
     * the given {@code Comparator<T>} and maintains the {@code Queue<T>}
     * sorted.
     *
     * @param <T>
     *            type of {@code Queue} entries
     * @param q
     *            the {@code Queue} to insert into
     * @param x
     *            the {@code T} to insert
     * @param order
     *            the {@code Comparator} defining the order for {@code T}
     * @updates q
     * @requires <pre>
     * IS_TOTAL_PREORDER([relation computed by order.compare method])  and
     * IS_SORTED(q, [relation computed by order.compare method])
     * </pre>
     * @ensures <pre>
     * perms(q, #q * <x>)  and
     * IS_SORTED(q, [relation computed by order.compare method])
     * </pre>
     */
    private static <T> void insertInOrder(Queue<T> q, T x, Comparator<T> order) {
        int howMany = q.length();
        boolean ins = false;
        for (int i = 0; i < howMany; i++) {
            T que = q.dequeue();
            int num = order.compare(x, que);
            if (!ins && num <= 0) {
                q.enqueue(x);
                ins = true;
            }
            q.enqueue(que);
        }
        if (!ins) {
            q.enqueue(x);
        }
    }

    /**
     * Sorts {@code this} according to the ordering provided by the
     * {@code compare} method from {@code order}.
     *
     * @param <T>
     *
     * @param order
     *            ordering by which to sort
     * @updates this
     * @requires IS_TOTAL_PREORDER([relation computed by order.compare method])
     * @ensures <pre>
     * perms(this, #this)  and
     * IS_SORTED(this, [relation computed by order.compare method])
     * </pre>
     */
    @Override
    public void sort(Comparator<T> order) {
        Queue<T> q = this.newInstance();
        while (this.length() > 0) {
            T x = this.dequeue();
            insertInOrder(q, x, order);
        }
        this.transferFrom(q);

    }
}
