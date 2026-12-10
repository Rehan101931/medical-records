public class Stack<T> {
    private Object[] theStack;
    private int nStackPointer = 0;
    public Stack(int stack_size) {
        theStack = new Object[stack_size];
    }
    public void push(T tobj) {
        if (nStackPointer < theStack.length) {
            theStack[nStackPointer] = tobj;
            nStackPointer++;
        }
    }
    @SuppressWarnings("unchecked")
    public T pop() {
        T obj = null;
        if (nStackPointer > 0) {
            obj = (T) theStack[nStackPointer - 1];
            nStackPointer--;
            theStack[nStackPointer] = null;
        }
        return obj;
    }
    @SuppressWarnings("unchecked")
    public T peek() {
        if (nStackPointer > 0) {
            return (T) theStack[nStackPointer - 1];
        }
        return null;
    }
    public boolean isEmpty() {
        return nStackPointer == 0;
    }
}
