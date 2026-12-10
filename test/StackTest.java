import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StackTest {

    @Test
    void push() {
        Stack<String> stack = new Stack<String>(100);
        stack.push("Godzilla");
        assertEquals("Godzilla", stack.peek());
        stack.push("King Kong");
        assertEquals("King Kong", stack.peek());
        stack.push("Psyduck");
        assertEquals("Psyduck", stack.peek());
        assertFalse(stack.isEmpty());
    }

    @Test
    void pop() {
        Stack<String> stack = new Stack<String>(100);
        stack.push("Godzilla");
        stack.push("King Kong");
        stack.push("Psyduck");
        assertEquals("Psyduck", stack.pop());
        assertEquals("King Kong", stack.pop());
        assertEquals("Godzilla", stack.pop());
        assertNull(stack.pop());

    }

    @Test
    void peek() {
        Stack<String> stack = new Stack<String>(100);
        stack.push("Crazy Diamond");
        stack.push("Killer Queen");
        assertEquals("Killer Queen", stack.peek());
        assertEquals("Killer Queen", stack.peek());
        assertEquals("Killer Queen", stack.pop());
        assertEquals("Crazy Diamond", stack.peek());
    }

    @Test
    void isEmpty() {
        Stack<String> stack = new Stack<String>(100);
        assertTrue(stack.isEmpty());
        stack.push("Mothra");
        assertFalse(stack.isEmpty());
        stack.pop();
        assertTrue(stack.isEmpty());
        assertNull(stack.peek());
        assertNull(stack.pop());
    }
    @Test
    void testFullStack() {
        Stack<String> stack = new Stack<String>(2);
        stack.push("Godzilla");
        stack.push("King Kong");
        stack.push("Zyguarde");
        assertEquals("King Kong", stack.pop());
        assertEquals("Godzilla", stack.pop());
        assertNull(stack.pop());
    }
    @Test
    void testIntegerStack() {
        Stack<Integer> stack = new Stack<Integer>(100);
        stack.push(10);
        stack.push(20);
        stack.push(30);
        assertEquals(Integer.valueOf(30), stack.pop());
        assertEquals(Integer.valueOf(20), stack.pop());
        assertEquals(Integer.valueOf(10), stack.pop());
        assertTrue(stack.isEmpty());
    }
}