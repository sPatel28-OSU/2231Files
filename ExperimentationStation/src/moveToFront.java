import components.queue.Queue;
import components.queue.Queue2;

/**
 * Finds {@code x} in {@code q} and, if such exists, moves it to the front of
 * {@code q}.
 *
 * @param <T>
 *            type of {@code Queue} entries
 * @param q
 *            the {@code Queue} to be searched
 * @param x
 *            the entry to be searched for
 * @updates q
 * @ensures <pre>
 * perms(q, #q)  and
 * if <x> is substring of q
 *  then <x> is prefix of q
 * </pre>
 */
private static <T> void moveToFront(Queue<T> q, T x) {

    Queue<T> found = new Queue2<T>();
    Queue<T> temp = new Queue2<T>();

    while (q.length() > 0) {
        T k = q.dequeue();
        if (k == x) {
            found.enqueue(k);
        }
        temp.enqueue(k);
    }

    while (found.length() > 0) {
        q.enqueue(found.dequeue());
    }

    while (temp.length() > 0) {
        q.enqueue(temp.dequeue());
    }
}
