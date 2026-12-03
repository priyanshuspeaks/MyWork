package DSA.Kunal_DSA.StacksAndQueues.QueueOwnImplementation;

// This is Dynamic Circular Queue :

public class DynamicQueue extends CircularQueue{
    // default constructor
    public DynamicQueue(){
        super(); 
    }

    // parameterized constructor
    public DynamicQueue(int size){
        super(size);  // call CircularQueue(int size);
    }

    @Override 
    public boolean insert(int item){
        if(isFull()){
            // double the size of array
            int[] temp = new int[data.length * 2];

            // copy all the previous items in new data
            for(int i = 0; i<data.length; i++){
                temp[i] = data[(front + i) % data.length];
            }
            // set the front and end in the updated size array :
            front = 0;  // at the very start
            end = data.length;  // at the index where the next element will be inserted
            data = temp;
        }

        // at this point we know array is not full so we can insert
        return super.insert(item);
    }
}
