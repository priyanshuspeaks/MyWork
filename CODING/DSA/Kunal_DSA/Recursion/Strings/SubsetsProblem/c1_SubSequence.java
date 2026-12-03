package Strings.SubsetsProblem;

import java.util.ArrayList;

// we have to find all the possible subsets of string.
// Subsets problem - Non adjacent collection of elemnts. Two subsets are different only based on unique elements
// and not the order of elements gives you two different subsets.

public class c1_SubSequence {
    
    // ⭐️ M#1: Just printing the subsets right in the calls :

    static void subSeq(String p, String up){  // p -> process string , up -> unprocess string
        if(up.isEmpty()){
            System.out.println(p);
            return;
        }

        // Now take the first char and make two recursion call - First you can take (accept) the char and Second is to ignore (reject) that char.
        char ch1st = up.charAt(0);

        subSeq(p + ch1st, up.substring(1));  // accept (take it)
        subSeq(p, up.substring(1));    // reject (ignore it)
    }

    // ⭐️⭐️ M#2: Storing all the subsets of string in the ArrayList : 

    static ArrayList<String> subSeq2(String p, String up, ArrayList<String> ans){
        if(up.isEmpty()){
            ans.add(p);  // ans.add(p) drops a subset string into the single shared bucket.
            return ans;  // it says, "Hey, I am done with my work. Here is the link to the bucket so that you can change it further in the same ArrayList"
        }

        char ch1st = up.charAt(0);

        subSeq2(p + ch1st, up.substring(1), ans);  // accept (take it)
        subSeq2(p, up.substring(1), ans);    // reject (ignore it)

        return ans;

    }

    // ⭐️⭐️⭐️ M#3: Storing all the subsets of string in the ArrayList (but now in creating ArrayList in body of function and not passing in arguments) : 

    static ArrayList<String> subSeq3(String p, String up){
        if(up.isEmpty()){
            // hume process(p) ko return krna h wo bhe list k form m kyuki left & right intajar kr rhe h list lene ko
            ArrayList<String> list = new ArrayList<>();  // only valid for one call
            list.add(p);
            return list;
        }

        char ch1st = up.charAt(0);

        ArrayList<String> left = subSeq3(p + ch1st, up.substring(1));
        ArrayList<String> right = subSeq3(p, up.substring(1));

        // At particular subtree left and right child ka solution he parent node ko jayega. So yha left and right ko merge krke previous funcn call ko bhej rhe h.
        left.addAll(right);  // can also do right.addAll(left) and return right. Here goal is to return all from left and right combined to previous calls.
        return left;
    }


     
    public static void main(String[] args) {
        subSeq("", "abc");

        ArrayList<String> ans = subSeq2("","abc", new ArrayList<>());
        System.out.println(ans);

        System.out.println(subSeq3("", "abc"));
        
    }
}
