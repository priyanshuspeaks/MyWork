package DSA.Kunal_DSA.StacksAndQueues.StackOwnImplenentation;

public class StackMain {
    public static void main(String[] args) throws StackException {
        CustomStack stack = new CustomStack(5);

        stack.push(23);
        stack.push(11);
        stack.push(8);
        stack.push(9);
        stack.push(19);
        // stack.push(19);    // Stack is full, can't insert further!

        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        System.out.println(stack.pop());
        // System.out.println(stack.pop());  // Stack is empty can't pop further


        System.out.println("Implementing Dynamic custom Stack : ");
        // Now there will we no any problem with push() as stack will never full

        DynamicStack stack2 = new DynamicStack(3);
        // CustomStack stack2 = new DynamicStack(3);  // same thing

        stack2.push(23);
        stack2.push(11);
        stack2.push(8);
        stack2.push(100);  // no problem occur // size doubled as it was fulled

        System.out.println(stack2.pop());
        System.out.println(stack2.pop());
        System.out.println(stack2.pop());
        System.out.println(stack2.pop());
       
      
        
        
    }
}
