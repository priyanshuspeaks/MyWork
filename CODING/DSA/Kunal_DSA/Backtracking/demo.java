package DSA.Kunal_DSA.Backtracking;

public class demo {

    static boolean find(String str, char target){
        if(str.length()==0) return false;
        for(int i=0; i<str.length(); i++){
            if(str.charAt(i)==target) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        String str = "priyanshu kumar";
        char target = 'r';

        System.out.println(find(str,target));

    }

}
