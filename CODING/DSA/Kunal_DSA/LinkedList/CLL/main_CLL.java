package DSA.Kunal_DSA.LinkedList.CLL;

public class main_CLL {
    public static void main(String[] args) {
        CLL list = new CLL();

        list.insert(0);
        list.insert(10);
        list.insert(20);
        list.insert(30);
        list.insert(40);
        list.insert(50);

        list.display();
    
        list.delete(50); // deleting tail 
        list.display();
        list.delete(30); // deleting any middle Node
        list.display();
        list.delete(0);  // deleting head Node
        list.display();
    }
}
