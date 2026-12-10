package livingstack;

import components.standard.Standard;

/**
 * Kernel interface for the LivingStack component.
 *
 * @param <T>
 *            type of elements stored in the stack
 *
 * @author Osama Almansour
 *
 */
public interface LivingStackKernel<T> extends Standard<LivingStack<T>> {

    /**
     * Pushes x onto the top of this stack.
     *
     * Existing creatures lose one health and gain one age. Creatures whose
     * health reaches zero or exceeds 30 are removed.
     *
     * @param x
     *            the element to be pushed
     * @aliases reference x
     * @updates this
     * @requires x is not null
     * @ensures <pre>
     * this.top() = x and
     * [every existing creature gains one age and loses one health] and
     * [creatures with health <= 0 or health > 30 are removed] and
     * [the new creature has health 10 and age 1]
     * </pre>
     */
    void push(T x);

    /**
     * Removes and returns the top element of this stack.
     *
     * @return the element removed from the top of this stack
     * @updates this
     * @requires this.length() > 0
     * @ensures <pre>
     * pop = [the element at the top of #this] and
     * this = [all elements of #this except its first element]
     * </pre>
     */
    T pop();

    /**
     * Returns the top element of this stack without removing it.
     *
     * @return the element at the top of this stack
     * @requires this.length() > 0
     * @ensures top = [the element at the top of this] and this = #this
     */
    T top();

    /**
     * Reports the number of elements in this stack.
     *
     * @return the number of elements in this stack
     * @ensures length = |this| and this = #this
     */
    int length();

    /**
     * Reports whether the creature with name x is fat.
     *
     * @param x
     *            the name of the creature to check
     * @return true if the first creature named x has more than 20 health; false
     *         otherwise
     * @requires x is not null
     * @ensures isFat = [the first creature named x exists and has health > 20]
     *          and this = #this
     */
    boolean isFat(T x);

    /**
     * Feeds every creature with name x.
     *
     * @param x
     *            the name of the creature to feed
     * @updates this
     * @requires x is not null
     * @ensures <pre>
     * [every creature named x gains one health] and
     * [creatures with health > 30 are removed]
     * </pre>
     */
    void feed(T x);

    /**
     * Returns the age of the creature with name x.
     *
     * @param x
     *            the name of the creature to check
     * @return the age of the first creature named x, or 0 if it does not exist
     * @requires x is not null
     * @ensures creatureAge = [the age of the first creature named x, or 0 if no
     *          such creature exists] and this = #this
     */
    int creatureAge(T x);

    /**
     * Returns the health of the creature with name x.
     *
     * @param x
     *            the name of the creature to check
     * @return the health of the first creature named x, or 0 if it does not
     *         exist
     * @requires x is not null
     * @ensures creatureHealth = [the health of the first creature named x, or 0
     *          if no such creature exists] and this = #this
     */
    int creatureHealth(T x);

    /**
     * Feeds every creature in this stack.
     *
     * @updates this
     * @ensures <pre>
     * [every creature gains one health and one age] and
     * [creatures with health > 30 are removed]
     * </pre>
     */
    void feedAll();

}