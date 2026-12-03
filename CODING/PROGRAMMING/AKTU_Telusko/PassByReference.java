public class PassByReference{

    static void change(Ref r){
        r.value = 100;
    }
    public static void main(String[] args) {
        Ref obj = new Ref();
        obj.value = 10;
        System.out.println(obj.value);
        change(obj);
        System.out.println(obj.value);

    }
}

class Ref{
    int value;
}