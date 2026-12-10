
import static org.junit.Assert.assertEquals;

import org.junit.Test;

import livingstack.LivingStack;
import livingstack.LivingStack1L;

/**
 * JUnit test fixture for {@code LivingStack}'s constructors and kernel methods.
 *
 * @author Osama Almansour
 *
 */
public class LivingStack1LTest {

    /**
     * Tests whether a new stack is empty.
     */
    @Test
    public void testIsEmpty() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        boolean isEmpty = yahoos.isEmpty();

        assertEquals(true, isEmpty);
    }

    /**
     * Tests pushing an element onto the stack.
     */
    @Test
    public void testPush() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");

        assertEquals(1, yahoos.length());
        assertEquals(false, yahoos.isEmpty());
    }

    /**
     * Tests getting the top element.
     */
    @Test
    public void testTop() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");
        yahoos.push("Joe");

        String result = yahoos.top();

        assertEquals("Joe", result);
    }

    /**
     * Tests that top does not remove the element.
     */
    @Test
    public void testTopDoesNotRemove() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");
        yahoos.push("Joe");

        yahoos.top();

        assertEquals(2, yahoos.length());
        assertEquals("Joe", yahoos.top());
    }

    /**
     * Tests popping an element from the stack.
     */
    @Test
    public void testPop() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");
        yahoos.push("Joe");

        String result = yahoos.pop();

        assertEquals("Joe", result);
        assertEquals(1, yahoos.length());
        assertEquals("Bob", yahoos.top());
    }

    /**
     * Tests that the stack follows LIFO order.
     */
    @Test
    public void testLIFO() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");
        yahoos.push("Joe");
        yahoos.push("Mike");

        assertEquals("Mike", yahoos.pop());
        assertEquals("Joe", yahoos.pop());
        assertEquals("Bob", yahoos.pop());

        assertEquals(true, yahoos.isEmpty());
    }

    /**
     * Tests the starting health of a new creature.
     */
    @Test
    public void testStartingHealth() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");

        assertEquals(10, yahoos.creatureHealth("Bob"));
    }

    /**
     * Tests the starting age of a new creature.
     */
    @Test
    public void testStartingAge() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");

        assertEquals(1, yahoos.creatureAge("Bob"));
    }

    /**
     * Tests that pushing another element decreases existing creature health.
     */
    @Test
    public void testHealthDecreasesOnPush() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");
        yahoos.push("Joe");

        assertEquals(9, yahoos.creatureHealth("Bob"));
        assertEquals(10, yahoos.creatureHealth("Joe"));
    }

    /**
     * Tests that pushing another element increases existing creature age.
     */
    @Test
    public void testAgeIncreasesOnPush() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");
        yahoos.push("Joe");

        assertEquals(2, yahoos.creatureAge("Bob"));
        assertEquals(1, yahoos.creatureAge("Joe"));
    }

    /**
     * Tests that feeding a creature increases its health.
     */
    @Test
    public void testFeed() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");

        yahoos.feed("Bob");
        yahoos.feed("Bob");
        yahoos.feed("Bob");

        assertEquals(13, yahoos.creatureHealth("Bob"));
    }

    /**
     * Tests that feeding all creatures increases their health and age.
     */
    @Test
    public void testFeedAll() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");
        yahoos.push("Joe");

        yahoos.feedAll();

        assertEquals(10, yahoos.creatureHealth("Bob"));
        assertEquals(11, yahoos.creatureHealth("Joe"));

        assertEquals(3, yahoos.creatureAge("Bob"));
        assertEquals(2, yahoos.creatureAge("Joe"));
    }

    /**
     * Tests whether a creature is considered fat.
     */
    @Test
    public void testIsFat() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");

        for (int i = 0; i < 11; i++) {
            yahoos.feed("Bob");
        }

        assertEquals(21, yahoos.creatureHealth("Bob"));
        assertEquals(true, yahoos.isFat("Bob"));
    }

    /**
     * Tests that a creature dies when its health exceeds 30.
     */
    @Test
    public void testCreatureDiesFromTooMuchFood() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");

        for (int i = 0; i < 21; i++) {
            yahoos.feed("Bob");
        }

        assertEquals(0, yahoos.creatureHealth("Bob"));
        assertEquals(0, yahoos.creatureAge("Bob"));
        assertEquals(0, yahoos.length());
    }

    /**
     * Tests that a creature dies after losing all its health.
     */
    @Test
    public void testCreatureDiesFromHunger() {

        LivingStack<String> yahoos = new LivingStack1L<>();

        yahoos.push("Bob");

        for (int i = 0; i < 10; i++) {
            yahoos.push("Joe");
        }

        assertEquals(0, yahoos.creatureHealth("Bob"));
        assertEquals(0, yahoos.creatureAge("Bob"));
        assertEquals(10, yahoos.length());
    }

}