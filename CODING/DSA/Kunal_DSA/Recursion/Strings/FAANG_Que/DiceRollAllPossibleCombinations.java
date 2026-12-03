package Strings.FAANG_Que;

import java.util.ArrayList;

public class DiceRollAllPossibleCombinations {
    public static void main(String[] args) {
        // dice("", 4);
        System.out.println(diceRet("", 4));
    }

    // M#1 : Direct Printing

    static void dice(String p, int target) {
        if (target == 0) {
            System.out.println(p);
            return;
        }

        for (int i = 1; i <= 6 && i <= target; i++) {
            dice(p + i, target - i);
        }
    }

    // M#2 : Returning ArrayList as soln

    static ArrayList<String> diceRet(String p, int target) {
        if (target == 0) {
            ArrayList<String> list = new ArrayList<>();
            list.add(p);
            return list;
        }

        ArrayList<String> list = new ArrayList<>();

        for (int i = 1; i <= 6 && i <= target; i++) {
            list.addAll(diceRet(p + i, target - i));
        }

        return list;
    }
}
