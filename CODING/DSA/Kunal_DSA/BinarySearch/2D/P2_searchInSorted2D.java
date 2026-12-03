public class P2_searchInSorted2D {

    static int[] searchSorted2D(int[][] matrix, int target){
        int row = matrix.length;  // no. of rows
        int col = matrix[0].length;  // no. of columns
        
        // if given matrix will have only one row then to handle it:
        if(row==1) return bs(matrix, target, 0, 0, col-1);

        int rStart = 0;
        int rEnd = row-1;
        int cMid = col/2;  // mid col = total col/2

        // run the loop till 2 rows are remaining :
        while(rStart < (rEnd-1)){  // to stop when 2 rows are left rStart will always be one less then rEnd
            // while this is true it will always have more then 2 rows remaining
            int m = rStart + (rEnd - rStart)/2;
            if(matrix[m][cMid] == target) return new int[] {m,cMid};
            if(target > matrix[m][cMid]) rStart = m;
            else rEnd = m;
        }

        // Now we have two rows left (if we didn't found target above):

        // step1 - check whether the mid column have the target element or not
        // we don't need BS here to search because only have to check in 2 rows in mid col
        if(matrix[rStart][cMid]==target) return new int[] {rStart,cMid};
        if(matrix[rEnd][cMid]==target) return new int[] {rEnd, cMid};  // Both rEnd & rStart + 1 are equal

        // if target not found in mid col then search in each of the 4 parts saprately using BS:

        // NOTE:
        // you MUST use rStart and rEnd for Rows (Not 0 & 1) When the while (rStart<(rEnd-1)) loop finishes,
        // the 2 remaining rows could be anywhere in the matrix (for eg, rows 4 and 5 in a 10-row matrix).

        // 1st part (Top-Left): Target is in rStart, to the left of cMid
        if (cMid - 1 >= 0 && target <= matrix[rStart][cMid - 1]) {
            return bs(matrix, target, rStart, 0, cMid - 1);
        }

        // 2nd part (Top-Right): Target is in rStart, to the right of cMid
        if (cMid + 1 < col && target >= matrix[rStart][cMid + 1] && target <= matrix[rStart][col - 1]) {
            return bs(matrix, target, rStart, cMid + 1, col - 1);
        }

        // 3rd part (Bottom-Left): Target is in rEnd, to the left of cMid
        if (cMid - 1 >= 0 && target <= matrix[rEnd][cMid - 1]) {
            return bs(matrix, target, rEnd, 0, cMid - 1);
        }

        // 4th part (Bottom-Right): Target is in rEnd, to the right of cMid
        if (cMid + 1 < col && target >= matrix[rEnd][cMid + 1]) {       
            return bs(matrix, target, rEnd, cMid + 1, col - 1);
        }
        return new int[] {-1, -1};
    }

    // search in the provided with the column range provided (for those 4 parts):
    static int[] bs(int[][] matrix, int target, int row, int cStart, int cEnd){
        // in column : s = cStart, e = cEnd, arr[m] = matrix[row][m]  
        while(cStart<=cEnd){
            int m = cStart + (cEnd-cStart)/2;
            if(target > matrix[row][m]) cStart = m+1; 
            else if(target < matrix[row][m]) cEnd = m-1;
            else return new int[] {row,m};
        }
        return new int[] {-1,-1};
    }
    public static void main(String[] args) {
        int[][] matrix = {
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,16}
        };
        int target = 11;

        System.out.println(java.util.Arrays.toString(searchSorted2D(matrix, target)));
    }
}






