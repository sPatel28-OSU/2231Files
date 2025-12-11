package components.waitingline;

import java.util.Iterator;

import components.queue.Queue;
import components.queue.Queue1L;

/**
 * Waiting Line Secondary methods implementation along with object methods.
 *
 * @param <T>
 */
public abstract class WaitingLineSecondary<T> implements WaitingLine<T> {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Entries private member.
     */
    private Queue<T> entries;

    /**
     * Create new rep.
     */
    private void createNewRep() {
        this.entries = new Queue1L<T>();
    }

    /*
     * Public members ---------------------------------------------------------
     */
    /**
     * No-argument constructor.
     */
    public WaitingLineSecondary() {
        this.createNewRep();
    }
    /*
     * Common methods (from Object) -------------------------------------------
     */

    @Override
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (!(obj instanceof WaitingLine<?>)) {
            return false;
        }
        WaitingLine<?> w = (WaitingLine<?>) obj;
        if (this.length() != w.length()) {
            return false;
        }
        Iterator<T> it1 = this.iterator();
        Iterator<?> it2 = w.iterator();
        while (it1.hasNext()) {
            T x1 = it1.next();
            Object x2 = it2.next();
            if (!x1.equals(x2)) {
                return false;
            }
        }
        return true;
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public int hashCode() {
        final int samples = 2;
        final int a = 37;
        final int b = 17;
        int result = 0;
        /*
         * This code makes hashCode run in O(1) time. It works because of the
         * iterator order string specification, which guarantees that the (at
         * most) samples entries returned by the it.next() calls are the same
         * when the two Queues are equal.
         */
        int n = 0;
        Iterator<T> it = this.iterator();
        while (n < samples && it.hasNext()) {
            n++;
            T x = it.next();
            result = a * result + b * x.hashCode();
        }
        return result;
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public String toString() {
        StringBuilder result = new StringBuilder("<");
        Iterator<T> it = this.iterator();
        while (it.hasNext()) {
            result.append(it.next());
            if (it.hasNext()) {
                result.append(",");
            }
        }
        result.append(">");
        return result.toString();
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public T front() {
        // TODO Auto-generated method stub
        Queue<T> temp = this.entries.newInstance();
        T k = this.entries.dequeue();

        while (this.entries.length() > 0) {
            temp.enqueue(this.entries.dequeue());
        }
        this.entries.enqueue(k);
        while (temp.length() > 0) {
            this.entries.enqueue(temp.dequeue());
        }
        return k;
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public T replaceFront(T x) {
        // TODO Auto-generated method stub
        Queue<T> temp = this.entries.newInstance();
        T k = this.entries.dequeue();
        while (this.entries.length() > 0) {
            temp.enqueue(this.entries.dequeue());
        }
        this.entries.enqueue(x);
        while (temp.length() > 0) {
            this.entries.enqueue(temp.dequeue());
        }

        return k;
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public void append(WaitingLine<T> w) {
        // TODO Auto-generated method stub
        while (w.length() > 0) {
            this.entries.enqueue(w.dequeue());
        }

    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public T removeEntry(int pos) {
        // TODO Auto-generated method stub
        int tempP = pos;
        Queue<T> temp = this.entries.newInstance();
        T k = null;
        while (tempP > 1) {
            k = this.entries.dequeue();
            tempP--;
            temp.enqueue(k);
        }
        k = this.entries.dequeue();
        while (this.entries.length() > 0) {
            temp.enqueue(this.entries.dequeue());
        }
        while (temp.length() > 0) {
            this.entries.enqueue(temp.dequeue());
        }
        return k;
    }

    // CHECKSTYLE: ALLOW THIS METHOD TO BE OVERRIDDEN
    @Override
    public int position(T w) {
        // TODO Auto-generated method stub
        Queue<T> temp = this.entries.newInstance();
        int pos = -1;
        int i = 0;
        while (this.entries.length() > 0) {
            T k = this.entries.dequeue();
            if (w.equals(k) && pos == -1) {
                pos = i;
            }
            temp.enqueue(k);
            i++;
        }
        while (temp.length() > 0) {
            this.entries.enqueue(temp.dequeue());
        }

        return pos;
    }

}
