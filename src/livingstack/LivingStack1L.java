
package livingstack;

/**
 * {@code LivingStack} represented as a doubly linked list of creatures.
 *
 * Each creature stores an element, health, and age. Creatures lose health and
 * gain age when another element is pushed onto the stack. Creatures can also be
 * fed to increase their health.
 *
 * @param <T>
 *            type of elements stored in the stack
 * @convention <pre>
 * preFront /= null and top /= null and
 * preFront.previous = null and top.next = null and
 * length >= 0 and
 * [there are exactly length nodes between preFront and top] and
 * [all actual nodes contain a non-null creature] and
 * [the next and previous references of all nodes are consistent] and
 * [every creature has health > 0 and health <= 30]
 * </pre>
 * @correspondence this = [the names of the creatures from preFront.next through
 *                 the node before top, in order]
 *
 * @author Osama Almansour
 *
 */
public class LivingStack1L<T> extends LivingStackSecondary<T> {

    /*
     * Private members --------------------------------------------------------
     */

    /**
     * Each creature contains a name, health, and age.
     */
    public class Creature {

        //for now i am making the health correlate to hunger
        private int health;
        private int age;
        private T name;

        /**
         * Creates a new creature with the given name.
         *
         * @param name
         *            the name of the creature
         * @requires name is not null
         * @ensures this.name = name and this.health = 10 and this.age = 1
         */
        public Creature(T name) {
            assert name != null : "Violation of: name is not null";

            this.name = name;
            this.health = 10;
            this.age = 1;
        }
    }

    /**
     * Each node contains a creature and references to the next and previous
     * nodes.
     */
    public class Node {

        private Creature creature;
        private Node next;
        private Node previous;

        /**
         * Creates a new node containing the given creature.
         *
         * @param creature
         *            the creature stored in this node, or null for a sentinel
         * @ensures this.creature = creature and this.next = null and
         *          this.previous = null
         */
        public Node(Creature creature) {
            this.creature = creature;
            this.next = null;
            this.previous = null;
        }
    }

    /**
     * The node before the first actual creature.
     */
    private Node preFront;

    /**
     * The node after the last actual creature.
     */
    private Node top;

    /**
     * Number of actual creatures in the stack.
     */
    private int length;

    /**
     * Creator of initial representation.
     *
     * @ensures this.length = 0 and this.preFront /= null and this.top /= null
     *          and this.preFront.next = this.top and this.top.previous =
     *          this.preFront
     */
    private void createNewRep() {
        this.preFront = new Node(null);
        this.top = new Node(null);
        this.preFront.next = this.top;
        this.top.previous = this.preFront;
        this.length = 0;
    }

    /*
     * Constructors -----------------------------------------------------------
     */

    /**
     * No-argument constructor.
     *
     * @ensures this.length = 0
     */
    public LivingStack1L() {
        this.createNewRep();
    }

    /*
     * Standard methods -------------------------------------------------------
     */

    /**
     * Returns a new instance of LivingStack1L.
     *
     * @return the new LivingStack
     * @ensures newInstance /= null and newInstance.length() = 0
     */
    @SuppressWarnings("unchecked")
    @Override
    public final LivingStack<T> newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    /**
     * Resets this stack.
     *
     * @clears this
     * @ensures this.length() = 0
     */
    @Override
    public final void clear() {
        this.createNewRep();
    }

    /**
     * Transfers the contents of source to this.
     *
     * @param source
     *            the stack to transfer from
     * @clears source
     * @replaces this
     * @requires source /= null and source /= this and source is of dynamic type
     *           LivingStack1L<?>
     * @ensures this = #source and source.length() = 0
     */
    @SuppressWarnings("unchecked")
    @Override
    public final void transferFrom(LivingStack<T> source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        assert source instanceof LivingStack1L<?> : "Violation of: source is of dynamic type LivingStack1L<?>";

        LivingStack1L<T> localSource = (LivingStack1L<T>) source;

        this.preFront = localSource.preFront;
        this.top = localSource.top;
        this.length = localSource.length;

        localSource.createNewRep();
    }

    /*
     * Kernel methods ---------------------------------------------------------
     */

    /**
     * Reports the number of elements in this stack.
     *
     * @return the number of elements in this stack
     * @ensures length = |this| and this = #this
     */
    @Override
    public final int length() {
        return this.length;
    }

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
    @Override
    public final void push(T x) {
        assert x != null : "Violation of: x is not null";

        Node current = this.preFront.next;

        while (current != this.top) {

            Node next = current.next;

            current.creature.health--;
            current.creature.age++;

            if (current.creature.health <= 0 || current.creature.health > 30) {

                //killing the nodes
                current.previous.next = current.next;
                current.next.previous = current.previous;
                this.length--;
            }

            current = next;
        }

        Creature newCreature = new Creature(x);
        Node newNode = new Node(newCreature);

        newNode.next = this.preFront.next;
        newNode.previous = this.preFront;

        this.preFront.next.previous = newNode;
        this.preFront.next = newNode;

        this.length++;
    }

    /**
     * Removes and returns the top element of this stack.
     *
     * @return the element removed from the top
     * @updates this
     * @requires this.length() > 0
     * @ensures <pre>
     * pop = [the element at the top of #this] and
     * this = [all elements of #this except its first element]
     * </pre>
     */
    @Override
    public final T pop() {
        assert this.length() > 0 : "Violation of: this /= empty";

        Node current = this.preFront.next;

        T data = current.creature.name;

        this.preFront.next = current.next;
        current.next.previous = this.preFront;

        //updating length
        this.length--;

        return data;
    }

    /**
     * Returns the top element without removing it.
     *
     * @return the element at the top of this stack
     * @requires this.length() > 0
     * @ensures top = [the element at the top of #this] and this = #this
     */
    @Override
    public final T top() {
        assert this.length() > 0 : "Violation of: this /= empty";

        return this.preFront.next.creature.name;
    }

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
    @Override
    public final void feed(T x) {
        assert x != null : "Violation of: x is not null";

        Node current = this.preFront.next;

        while (current != this.top) {
            Node next = current.next;

            if (current.creature.name.equals(x)) {

                current.creature.health++;

                if (current.creature.health > 30) {

                    current.previous.next = current.next;
                    current.next.previous = current.previous;
                    this.length--;

                }
            }

            current = next;
        }
    }

    /**
     * Reports whether the creature named x is fat.
     *
     * @param x
     *            the name of the creature to check
     * @return true if its health is greater than 20, false otherwise
     * @requires x is not null
     * @ensures isFat = [the first creature named x exists and has health > 20]
     *          and this = #this
     */
    @Override
    public final boolean isFat(T x) {
        assert x != null : "Violation of: x is not null";

        boolean fat = false;
        Node current = this.preFront.next;
        boolean found = false;

        //preventing loop from looping to last element
        while (current != this.top && !found) {
            if (current.creature.name.equals(x)) {
                if (current.creature.health > 20) {
                    fat = true;

                }

                found = true;

            }

            current = current.next;
        }

        return fat;
    }

    /**
     * Returns the age of the creature named x.
     *
     * @param x
     *            the name of the creature to check
     * @return the age of the creature, or 0 if it does not exist
     * @requires x is not null
     * @ensures creatureAge = [the age of the first creature named x, or 0 if no
     *          such creature exists] and this = #this
     */
    @Override
    public final int creatureAge(T x) {
        assert x != null : "Violation of: x is not null";

        //preventing loop from looping to last element
        boolean found = false;

        int age = 0;
        Node current = this.preFront.next;

        while (current != this.top && !found) {
            if (current.creature.name.equals(x)) {

                age = current.creature.age;
                found = true;
            }

            current = current.next;
        }

        return age;
    }

    /**
     * Returns the health of the creature named x.
     *
     * @param x
     *            the name of the creature to check
     * @return the health of the creature, or 0 if it does not exist
     * @requires x is not null
     * @ensures creatureHealth = [the health of the first creature named x, or 0
     *          if no such creature exists] and this = #this
     */
    @Override
    public final int creatureHealth(T x) {
        assert x != null : "Violation of: x is not null";

        //preventing loop from looping to last element
        boolean found = false;

        int health = 0;
        Node current = this.preFront.next;

        while (current != this.top && !found) {
            if (current.creature.name.equals(x)) {

                health = current.creature.health;
                found = true;
            }

            current = current.next;
        }

        return health;
    }

    /**
     * Feeds every creature in this stack.
     *
     * Every creature gains one health and one age. Creatures with health
     * greater than 30 are removed.
     *
     * @updates this
     * @ensures <pre>
     * [every creature gains one health and one age] and
     * [creatures with health > 30 are removed]
     * </pre>
     */
    @Override
    public final void feedAll() {

        Node current = this.preFront.next;

        while (current != this.top) {
            Node next = current.next;

            current.creature.health++;
            current.creature.age++;

            if (current.creature.health > 30) {

                //killing the fat nodes
                current.previous.next = current.next;
                current.next.previous = current.previous;
                this.length--;
            }

            current = next;
        }
    }

}