import org.w3c.dom.Node;

import javax.swing.tree.TreeNode;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class Stack<T> {
    @SuppressWarnings("unchecked")
    private int stackPointer;
    private Object[] theStack = null;
    Stack<PatientTree.TreeNode> treeNodeStack;
    Stack<PatientTree.TreeNode> iterationStack;
    PatientTree.TreeNode left, right, parent, child;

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

    private void findLeftmost(PatientTree.TreeNode startingNode, Stack<PatientTree.TreeNode> stack) {
        PatientTree.TreeNode node = startingNode;
        while (node != null) {
            // push this node on the stack
            stack.Push(node);
            // proceed to left child node
            node = node.left;
        }
    }

    private PatientTree.TreeNode Next() {
        if (iterationStack == null) {
            iterationStack = new Stack<>(100);
        }
        PatientTree.TreeNode returnNode = iterationStack.Pop();
        if (returnNode != null && returnNode.right != null) {
            findLeftmost(returnNode.right, iterationStack);
        }
        return returnNode;
    }
}