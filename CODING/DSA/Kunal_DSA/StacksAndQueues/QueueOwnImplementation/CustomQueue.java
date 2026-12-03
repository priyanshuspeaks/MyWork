package DSA.Kunal_DSA.StacksAndQueues.QueueOwnImplementation;

public class CustomQueue {
    // Queue is implemented using two pointers : one pointig to where it remove and other where from insert.
    // But here we try to do hard things so we only take one pointer 

    protected int[] data;
    private static final int DEFAULT_SIZE =  10;

    public CustomQueue(int size){
        this.data = new int[size];
    }

    // Nothing new just we will move pointer after inserting item. Always pointing to end
    int end = 0;

    public boolean isFull(){
        return end==data.length;
    }

    public boolean isEmpty(){
        return end==0;
    }

    public boolean insert(int item){
        if(isFull()) return false;
        data[end++] = item;
        return true;
    }

    public int remove() throws Exception{  // takes O(n) time bcoz shifting element using loop
        // In queue remove happens from front side not end side
        if(isEmpty()){
            throw new Exception("Queue is already empty can't remove further!");
        }
        int removed = data[0];

        // shift the elments left such that very first element eliminated
        for(int i=1; i<data.length; i++){
            data[i-1] = data[i];
        }
        return removed;
    }

    public int front() throws Exception{
        if(isEmpty()){
            throw new Exception("Stack is Empty!");
        }
        return data[0];
    }

    public void display(){
        for(int i=0; i<data.length; i++){
            System.out.print(data[i] + " ");
        }
        System.out.println("END");
    }
}
