package DSA.Kunal_DSA.Heap_HashmapAndHashtable;

public class Hashcode {
    public static void main(String[] args) {
        String str = "Priyanshu";
        Integer a = 9298;
        Character ch = 'x';

        Demo demo = new Demo();
        
        System.out.println(str.hashCode());
        System.out.println(a.hashCode());
        System.out.println(ch.hashCode());
        System.out.println(demo.hashCode());
    }
}

class Demo{
    int value;
}


 