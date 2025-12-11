package components.waitingline;

/**
 * {@code WaitingLineKernel} enhanced with secondary methods.
 *
 * @param <T>
 *            type of {@code WaitingLine} entries
 * @mathdefinitions {@code
 * IS_TOTAL_PREORDER (
 *   r: binary relation on T
 *  ) : boolean is
 *  for all x, y, z: T
 *   ((r(x, y) or r(y, x))  and
 *    (if (r(x, y) and r(y, z)) then r(x, z)))
 *
 * IS_SORTED (
 *   s: string of T,
 *   r: binary relation on T
 *  ) : boolean is
 *  for all x, y: T where (<x, y> is substring of s) (r(x, y))
 * }
 */
public interface WaitingLine<T> extends WaitingLineKernel<T> {
    /**
     * Reports the front of {@code this}.
     *
     * @return the front entry of {@code this}
     * @aliases reference returned by {@code front}
     * @requires {@code this /= <>}
     * @ensures {@code <front> is prefix of this}
     */
    T front();

    /**
     * Replaces the front of {@code this} with {@code x}, and returns the old
     * front.
     *
     * @param x
     *            the new front entry
     * @return the old front entry
     * @aliases reference {@code x}
     * @updates this
     * @requires {@code this /= <>}
     * @ensures {@code
     * <replaceFront> is prefix of #this  and
     * this = <x> * #this[1, |#this|)
     * }
     */
    T replaceFront(T x);

    /**
     * Concatenates ("appends") {@code w} to the end of {@code this}.
     *
     * @param w
     *            the {@code WaitingLine} to be appended to the end of
     *            {@code this}
     * @updates this
     * @clears w
     * @ensures this = #this * #w
     */
    void append(WaitingLine<T> w);

    /**
     * Removes and returns the entry at position pos of {@code this}.
     *
     * @return entry removed at position pos
     * @param pos
     *            position at which variable will be removed
     * @updates this
     * @requires {@code this /= <>} and 0 <= pos and pos <= |this|
     * @ensures {@code #this = <removeEntry> * this}
     */
    T removeEntry(int pos);

    /**
     * Finds position of which w is at in {@code this}.
     *
     * @return index at which entry is at or -1 if not.
     * @param w
     *            the entry in {@code this}
     * @requires w is in {@code this} and {@code this /= <>}
     * @ensures int pos = position of w in {@code this}
     */
    int position(T w);
}
