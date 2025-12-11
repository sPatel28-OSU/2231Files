import components.map.Map.Pair;
import components.queue.Queue;
import components.queue.Queue2;

/**
 * Finds pair with first component {@code key} and, if such exists, moves it to
 * the front of {@code q}.
 * 
 * @param <K>
 *            type of {@code Pair} key
 * @param <V>
 *            type of {@code Pair} value
 * @param q
 *            the {@code Queue} to be searched
 * @param key
 *            the key to be searched for
 * @updates q
 * @ensures <pre>
 * perms(q, #q)  and
 * if there exists value: V (<(key, value)> is substring of q)
 *  then there exists value: V (<(key, value)> is prefix of q)
 * </pre>
 */
private static <K, V> void moveToFront(Queue<Pair<K, V>> q, K key) {
    Queue<Pair<K, V>> found = new Queue2<Pair<K, V>>();
    Queue<Pair<K, V>> temp = new Queue2<Pair<K, V>>();

    while (q.length() > 0) {
        Pair<K, V> k = q.dequeue();
        if (k.key() == key) {
            found.enqueue(k);
        }
        temp.enqueue(k);
    }

    if (found.length() > 0) {
        q.enqueue(found.dequeue());
    }

    while (temp.length() > 0) {
        q.enqueue(temp.dequeue());
    }
}
