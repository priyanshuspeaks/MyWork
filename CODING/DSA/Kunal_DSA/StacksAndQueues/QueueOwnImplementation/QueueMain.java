package DSA.Kunal_DSA.StacksAndQueues.QueueOwnImplementation;

public class QueueMain {
    public static void main(String[] args) throws Exception {
        CustomQueue queue = new CustomQueue(5);
        queue.insert(10);
        queue.insert(20);
        queue.insert(30);
        queue.insert(40);

        queue.display();

        System.out.println("removed : " + queue.remove());

         queue.display();
    }
}
