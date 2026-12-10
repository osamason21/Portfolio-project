package livingstack;

/**
 * Secondary methods for the LivingStack component.
 *
 * @param <T>
 *            type of elements stored in the stack
 *
 * @author Osama Almansour
 *
 */
public abstract class LivingStackSecondary<T> implements LivingStack<T> {

    /**
     * Reports whether this stack is empty.
     *
     * @return true if this stack is empty, false otherwise
     * @ensures isEmpty = (this.length() = 0) and this = #this
     */
    @Override
    public final boolean isEmpty() {
        return this.length() == 0;
    }

}