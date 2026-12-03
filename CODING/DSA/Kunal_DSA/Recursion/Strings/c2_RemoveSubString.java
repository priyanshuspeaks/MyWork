package Strings;

public class c2_RemoveSubString {
    // 👉 Removing "apple" substring from the given string
     static void remove(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);
        
        if(up.startsWith("apple")){
            remove(p, up.substring("apple".length()));
        }
        else remove(p + ch, up.substring(1));
    }

    // 2️⃣ M#2 :

    static String remove2(String up){
        if(up.isEmpty()) return "";

        char ch = up.charAt(0);

        if(up.startsWith("apple")){
            return remove2(up.substring("apple".length()));
        }
        else return ch + remove2(up.substring(1));
    }


    // 👉 Removing "app" substring only if substring "apple" is not present, else not remove anything
    
    static String remove3(String up){
        if(up.isEmpty()) return "";

        char ch = up.charAt(0);

        if(up.startsWith("app") && !up.startsWith("apple")){
            return remove3(up.substring("app".length()));
        }
        else return ch + remove3(up.substring(1));
    }
    public static void main(String[] args) {
        
        String str = "heyappleyouarefuckinggoodapple";
        remove("", str);

        System.out.println(remove2(str));

        String str2 = "heyappleapptofuckinggoodapp";

        System.out.println(remove3(str2));
    }
}
