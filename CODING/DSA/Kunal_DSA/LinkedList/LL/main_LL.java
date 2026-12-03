package DSA.Kunal_DSA.LinkedList.LL;

public class main_LL {
    public static void main(String[] args) {
        LL list = new LL();

        list.insertFirst(3);
        list.insertFirst(2);
        list.insertFirst(16);
        list.insertFirst(31);

        // Till now it will be 31,16,2,3 (bcoz each of them added in the first posn)

        list.insertLast(49);
        list.insertLast(50);

        list.insert(99, 4);
        list.insert(100, 6);

        list.display();

        System.out.println(list.deleteFirst());

        list.display();

        System.out.println(list.deleteLast());

        list.display();

        System.out.println(list.delete(3));

        list.display();

        System.out.println(list.findNode(49));

        list.insertRec(999, 2);
         list.display();
    }
}




 