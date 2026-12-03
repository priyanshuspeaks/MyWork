package DSA.Kunal_DSA.Backtracking.Maze;

// Paths - Left(L), Right(R), Up(U), Down(D)

public class C3_mazeAllPath {

    static void allPath(String p, int r, int c, boolean[][] matrixCell){
        if(r==matrixCell.length-1 && c==matrixCell[0].length-1){
            System.out.println(p);
            return;
        }

        if (!matrixCell[r][c]) {
            return;
        }

        // I am considering this block in my path
        // Hence i will set it as false.
        matrixCell[r][c] = false;  // make the changes (marked visited)

        if(r<matrixCell.length-1) allPath(p+"D", r+1, c, matrixCell);
        if(c<matrixCell[0].length-1) allPath(p+"R", r, c+1, matrixCell);
        if(r>0) allPath(p+"U", r-1, c, matrixCell);
        if(c>0) allPath(p+"L", r, c-1, matrixCell);

        // This is the line where function will be over
        // Before the function gets removed (end), also remove the changes that where made by that function.
        matrixCell[r][c] = true;  // revert the change (Backtracking)
    }
    public static void main(String[] args) {
        boolean[][] matrixCell = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };

        allPath("",0,0,matrixCell);
    }
}




