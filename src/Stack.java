import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Stack<T> {
    @SuppressWarnings("unchecked")
    private int stackPointer;
    private Object[] theStack = null;
//    Stack<TreeNode> iterationStack = new Stack<TreeNode>(100);

    public Stack(int stack_size) {
        theStack = new Object[stack_size];
        stackPointer = 0;
    }

    public void Push(T tobj) {
        int currentStackPos = 0;
        Stack stack = new Stack(currentStackPos);
        //write to array position of stack pointer
        theStack[stackPointer] = currentStackPos;
        //increment stack pointer
        while (stackPointer < theStack.length) {
            stackPointer++;
        }
    }

    public T Pop() {
        T obj = null;
        int refPointer = 0;
        if (stackPointer > 0) {
            obj = (T) theStack[stackPointer - 1];
            theStack[stackPointer - 1] = null;
            stackPointer--;
        }
        return obj;
    }

    public Stack Empty() {
        Stack stack = new Stack(theStack.length);
        //pop items off the stack until null
        while (stack != null) {
            stack.Pop();
        }
        return stack;
    }



}