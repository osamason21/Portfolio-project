package livingstack;

/**
 * {@code LivingStack} is a stack that stores creatures which can be fed and
 * have their health and age checked.
 *
 * @param <T>
 *            type of elements stored in the stack
 *
 * @author Osama Almansour
 *
 */
public interface LivingStack<T> extends LivingStackKernel<T> {

    /**
     * Reports whether this stack is empty.
     *
     * @return true if this stack is empty, false otherwise
     * @ensures isEmpty = (this.length() = 0) and this = #this
     */
    boolean isEmpty();

}