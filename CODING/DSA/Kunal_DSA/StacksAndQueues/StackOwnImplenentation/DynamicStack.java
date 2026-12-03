package DSA.Kunal_DSA.StacksAndQueues.StackOwnImplenentation;

public class DynamicStack extends CustomStack{
    
    // default constructor
    public DynamicStack(){
        super(); // call the constructor of parent class i.e, here CustomStack
        // call CustomStack() constructor
    }

    // parameterized constructor
    public DynamicStack(int size){
        super(size);  // call CustomStack(int size);
    }

    // we have no problem due to size with pop(), peek(), isFull() and isEmpty as no problem with size
    // only problem is with pop()  =>  so need to override it

    @Override 
    public boolean push(int item){
        if(this.isFull()){
            // double the array size
            int[] temp = new int[2 * data.length];

            // copy all the previous items into the new temp array
            for(int i=0; i<data.length; i++){
                temp[i] = data[i];
            }
            data = temp;
        }

        // Now we checked for size and if it is full we successfully doubled the size 
        // so we can insert :
        
        return super.push(item);
    }
}
