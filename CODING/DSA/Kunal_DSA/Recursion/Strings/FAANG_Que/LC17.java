package Strings.FAANG_Que;

import java.util.ArrayList;
import java.util.List;

// Q. Letters Combination of a Phone Number

public class LC17 {

    // 👉 M#1: By taking List in Argument

    static List<String> phoneNo(String p, String up, String[] match, List<String> ans){
        if(up.isEmpty()){
            ans.add(p);
            return ans;
        }
        char ch = up.charAt(0);
        int end = match[ch-'0'].length();

        for(int i=0; i<end; i++){
            phoneNo(p+match[ch-'0'].charAt(i),up.substring(1),match, ans);
        }
        return ans;
    }

    // M#2 : By making List in the body of funcn then returning it

    static List<String> phoneNo2(String p, String up, String[] match){
        if(up.isEmpty()){
            List<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }
        char ch = up.charAt(0);
        int end = match[ch-'0'].length();

        List<String> ans = new ArrayList<>();

        for(int i=0; i<end; i++){
            ans.addAll(phoneNo2(p+match[ch-'0'].charAt(i),up.substring(1),match));
        }
        return ans;
    }

    // 👉 To count number of Permutations :

    static int countPermutations(String p, String up, String[] match){
        if(up.isEmpty()){
            return 1;
        }
        char ch = up.charAt(0);
        int end = match[ch-'0'].length();

        int count = 0;

        for(int i=0; i<end; i++){
            count = count + countPermutations(p+match[ch-'0'].charAt(i),up.substring(1),match);
        }
        return count;
    }
    public static void main(String[] args) {
        String digits = "23";
        String[] match = {
            "",
            "",
            "abc",
            "def",
            "ghi",
            "jkl",
            "mno",
            "pqrs",
            "tuv",
            "wxyz"
        };

        List<String> ans = new ArrayList<>();
        System.out.println(phoneNo("",digits,match,ans));

        System.out.println(phoneNo2("", digits, match));

        // Number of Permutations
        System.out.println(countPermutations("", digits, match));
    }
}
