package DSA.Kunal_DSA.Backtracking.Maze;

import java.util.ArrayList;

public class C1_maze {

    // 👉 Number of paths to reach goal (Down & Right):

    static int maze(int r, int c){
        if(r==1 || c==1) return 1;

        int left = maze(r-1, c);
        int right = maze(r, c-1);
        return left + right;
    }

    // 👉 To print all the possible paths to reach Goal from start (Down & Right):

    static void mazePath(String p, int r, int c){
        if(r==1 && c==1){
            System.out.println(p);
        }
        if(r>=1) mazePath(p+"D", r-1, c);   // to go down (left recursion tree)
        if(c>=1) mazePath(p+"R", r, c-1);   // to go right (right recursion tree)
    }

    // 👉 To return all the paths in ArrayList (Down & Right):

    static ArrayList<String> mazePathReturn(String p, int r, int c){
        if(r==1 && c==1){
            ArrayList<String> lst = new ArrayList<>();
            lst.add(p);
            return lst;
        }

        ArrayList<String> ans = new ArrayList<>();

        if(r>=1) ans.addAll(mazePathReturn(p+"D", r-1, c));   // to go down (left recursion tree)
        if(c>=1) ans.addAll(mazePathReturn(p+"R", r, c-1));   // to go right (right recursion tree)

        return ans;
    }

    // 👉 All possible paths if considering Vertical(Down), Horizontal(Right) and also Diagonal

    static ArrayList<String> mazePathDiagonal(String p, int r, int c){
        if(r==1 && c==1){
            ArrayList<String> lst = new ArrayList<>();
            lst.add(p);
            return lst;
        }

        ArrayList<String> ans = new ArrayList<>();

        if(r>=1) ans.addAll(mazePathDiagonal(p+"V", r-1, c));               // to go Vertical (Down)
        if(c>=1) ans.addAll(mazePathDiagonal(p+"H", r, c-1));              // to go Horizontal (Right)
        if(r>=1 && c>=1) ans.addAll(mazePathDiagonal(p+"D", r-1, c-1));   // to go Diagonal

        return ans;
    }
    public static void main(String[] args) {
        int r = 3;
        int c = 3;

        // No. of paths possible 
        System.out.println(maze(r,c));

        // Print all possible paths
        mazePath("", r, c);

        // Paths stored in list
        System.out.println(mazePathReturn("", r, c));

        // All possible paths if considering Vertical(Down), Horizontal(Right) and also Diagonal
        System.out.println(mazePathDiagonal("", r, c));

    }
}
