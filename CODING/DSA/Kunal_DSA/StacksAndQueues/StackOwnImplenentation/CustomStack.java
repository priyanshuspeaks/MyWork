package DSA.Kunal_DSA.StacksAndQueues.StackOwnImplenentation;

public class CustomStack {

    protected int[] data;
    private static final int DEFAULT_SIZE =  10;

    int ptr = -1;
    // The concept to insert and delete element in stack we implementing as :
    // At start when zero every where in stack (array) out pointer is at -1 index as we want to add the first element
    // we first do ptr++ then add to new index and go on same like that.. And when delete we first delete then do ptr--
    // In this way we can only access the element at the top (or as per array you can say end) bcz ptr will always at top/end

    CustomStack(){
        this(DEFAULT_SIZE); 
        // this will run and call parameterised constructor (bottom one) if size not given at creation of obj
    }

    CustomStack(int size){
        this.data = new int[size];
    }
    
    public boolean push(int item){
        if(isFull()){
            System.out.println("Stack is full, can't insert further!");
            return false;
        }
        ptr++;
        data[ptr] = item;
        return true;
    }

    public boolean isFull(){
        return ptr==data.length-1; // ptr is at last index (it add further ptr++ go out of bound)
    }

    public boolean isEmpty(){
        return ptr==-1;
    }

    public int pop() throws StackException{
        if(isEmpty()){
            throw new StackException("Can't pop form an empty Stack");
        }
        // int removed = data[ptr];
        // ptr--;
        // return removed;

        return data[ptr--];
    }

    public int peek() throws StackException{
        if(isEmpty()) throw new StackException("Can't peek from an empty stack!");
        return data[ptr];
    }

}
