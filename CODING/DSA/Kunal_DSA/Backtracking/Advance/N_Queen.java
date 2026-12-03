package DSA.Kunal_DSA.Backtracking.Advance;

public class N_Queen {

    // Main queen function

    static int queens(boolean[][] board, int r){
        if(r==board.length){
            display(board);
            System.out.println();
            return 1;
        }
        int count = 0;

        // Recursive call se har row (0,1,2,3..) traverse ho jayegi.
        // For each row, saari columns ko check karne ke liye for loop use hoga.

        for(int col = 0; col<board.length; col++){
            if(isSafe(board,r,col)){
                board[r][col] = true;
                count = count + queens(board, r+1);
                board[r][col] = false;
            }
        }

        return count;
    }

    // Function to print the board matrix when we find a valid way to place N queens
    static void display(boolean[][] board){
        for(boolean[] row: board){
            for(boolean element: row){
                if(element){
                    System.out.print("Q ");
                }
                else System.out.print("- ");
            }
            System.out.println();
        }
    }

    // Function for checking if a queen is safe to place at current (r, c) or not

    static boolean isSafe(boolean[][] board, int r, int c){
        // NOTE: We only have to check the upward part of the board, because rows below 'r' are not filled yet.
        // NOTE:  jitna column side jayega exactly utna he diagonal cell cover hoga
        // 1. Check vertical (upward in same column)
        for(int i=r-1; i>=0; i--){  // previous rows (r-1 down to 0) in the same column 'c'
            if(board[i][c]) return false;
        }

        // 2. Check left diagonal (upward-left)
        // Left diagonal side: row & column dono 1 se decrease hote hain (r-i, c-i).
        // Where to stop? Max steps left diagonal me kitna ja sakte hain = Math.min(r, c)
        for(int i=1; i<=Math.min(r,c); i++){
            if(board[r-i][c-i]) return false;
        }

        // 3. Check right diagonal (upward-right)
        // Right diagonal side: row 1 se decrease hoti hai (r-i) & column 1 se increase hota hai (c+i).
        // Where to stop? Row steps limit 'r' hai, & column steps limit (board.length - c - 1) hai -> Math.min(r, board.length - c - 1)
        for(int i=1; i<=Math.min(r, board.length-c-1); i++){
            if(board[r-i][c+i]) return false;
        }
        
        // Agar vertical, left diagonal, ya right diagonal kahin bhi violation nahi hai to queen (r, c) par safe hai
        return true;
    }
    public static void main(String[] args) {
        int n = 5;

        boolean[][] board = new boolean[n][n];  // by default boolean array has false filled in it.
        int noOfWays = queens(board, 0);
        System.out.println("No. of ways to place n queens in n*n matrix is " + noOfWays);
    }
}
