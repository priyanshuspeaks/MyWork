package DSA.Kunal_DSA.Backtracking.Maze;

public class C2_mazeObstacle {

    // Here we are assuming and solving as per : start is (0,0) and goal is (r,c)

    static void PathRestrictions(String p, int r, int c, boolean[][] matrixBlock){
       if(r==matrixBlock.length-1 && c ==matrixBlock[0].length-1){
        System.out.println(p);
        return;
       }
       if(matrixBlock[r][c]==false)  return;  // To return -  as we hit the false block so we can reject that path
       
       // didn't used <= bcoz as it will go for recursion call for r=3 or c=3 it will crash at line 12 (IndxOutOfBound)
       if(r < matrixBlock.length-1) PathRestrictions(p+"D",r+1,c,matrixBlock);
       if(c < matrixBlock[0].length-1) PathRestrictions(p+"R",r,c+1,matrixBlock);

    }
    public static void main(String[] args) {


        // Represents a matric that show which blocks are not allowed through which you can take the path
        boolean[][] matrixBlock = {
            {true, true, true},
            {true, false, true},
            {true, true, true}
        };

        PathRestrictions("", 0, 0, matrixBlock);
        
    }
}


