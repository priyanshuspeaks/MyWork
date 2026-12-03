package DSA.Kunal_DSA.LinkedList.DLL;

public class main_DLL {
   public static void main(String[] args) {
        DLL list = new DLL();
        list.insertFirst(10);
        list.insertFirst(20);
        list.insertFirst(30);
        list.display();

        list.insertLast(99);
        list.insertLast(100);
        list.display();

        System.out.println();

        // Testing insertAfterValue
        System.out.println("--- Testing insertAfterValue ---");
        list.insertAfterValue(20, 65); // Insert 65 after 20
        list.display();

        // Testing insertAtIndex
        System.out.println("--- Testing insertAtIndex ---");
        list.insertAtIndex(88, 2); // Insert 88 at index 2
        list.display();
   }

}
