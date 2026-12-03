package Strings;

public class c1_RemoveAll_a {

    // ⭐️ M#1 : By taking two arguments - one is the input string (up - unprocess) and other the required string (p - process string)

   static void removeA(String p, String up){
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }
        char ch = up.charAt(0);  // 0th index char of string

        if(ch!='a'){
            removeA(p+ch, up.substring(1));
        }
        else removeA(p, up.substring(1));
    }

    // ⭐️⭐️ M#2 : Only taking one argument (Imp. Concept for Recursion)

    static String removeA2(String up){
        if(up.isEmpty()) return "";

        char ch = up.charAt(0);  // 0th index char of string

        if(ch!='a'){
            return ch + removeA2(up.substring(1));
        }
        else return removeA2(up.substring(1));
    }
    public static void main(String[] args) {
        
        String str = "affaasdfafada";
        removeA("", str);

        System.out.println(removeA2(str));
    }
}
