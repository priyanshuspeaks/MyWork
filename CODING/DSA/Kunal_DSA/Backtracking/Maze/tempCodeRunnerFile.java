package DSA.Kunal_DSA.Backtracking.Maze;

// Paths - Left(L), Right(R), Up(U), Down(D)

public class mazeAllPath {

    static void allPath(String p, int r, int c, boolean[][] matrixCell){
        if(r==matrixCell.length-1 && c==matrixCell[0].length-1){
            System.out.println(p);
            return;
        }

        matrixCell[r][c] = false;
        if(r<matrixCell.length-1) allPath(p+"D", r+1, c, matrixCell);
        if(c<matrixCell[0].length-1) allPath(p+"R", r, c+1, matrixCell);
        if(r>0) allPath(p+"U", r-1, c, matrixCell);
        if(c>0) allPath(p+"L", r, c-1, matrixCell);

        matrixCell[r][c] = true;
    }
    public static void main(String[] args) {
        boolean[][] matrixCell = {
            {true, true, true},
            {true, true, true},
            {true, true, true}
        };

        allPath("",3,3,matrixCell);
    }
}
