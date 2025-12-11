import components.list.List;

/*
 * Class to do retreat method.
 */
public abstract class ListNodeMethodThing<T> implements List<T> {
    /**
     * Retreats the position in {@code this} by one.
     *
     * @updates this
     * @requires this.left /= <>
     * @ensures <pre>
     * this.left * this.right = #this.left * #this.right  and
     * |this.left| = |#this.left| - 1
     * </pre>
     */
    @Override
    public void retreat() {
        int left = this.leftLength() - 1;
        this.moveToFinish();
        while (left > 0) {
            this.advance();
            left--;
        }
    }
}
