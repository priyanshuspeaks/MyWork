import java.util.*;

public class P1_Stack {
    public static void main(String[] args) {
        // stack = LIFO data structure. Last-In First-Out
        // stores objects into a sort of "vertical tower" 
        // push() to add to the top
        // pop() to remove from the top

        Stack<String> stack = new Stack<>(); 

        // Methods in Stack:
        // .push(elemnt) => push elemnt at top
        // .pop() => pop elemnt from top and return it  ✨{ NOTE: pop() throws exception if stack get underflow.}
        // .empty() => Return true/false whether stack is empty or not
        // .peek() => To know the top most elemnt (without popping)
        // .search(elemnt) => Return position (wrt top) of elment in stack (-1 if not found)

        stack.push("Badminton");
        stack.push("Cricket");
        stack.push("Chess");

        System.out.println(stack.empty());

        System.out.println(stack);

        String missyou = stack.pop();

        System.out.println(missyou);
        System.out.println(stack);

        System.out.println(stack.peek());

        System.out.println(stack.search("Badminton"));
        System.out.println(stack.search("Cricket"));
        System.out.println(stack.search("Hockey"));


        // uses of stacks?
        // 1. undo/redo features in text editors
        // 2. moving back/forward through browser history
        // 3. backtracking algorithms (maze, file directories)
        // 4. calling functions [call stack)
    }
}
