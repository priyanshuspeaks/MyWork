import java.util.Arrays;

public class P1_searchIn2DRowColumnWiseSortedMatrix {

    static int[] search2D(int[][] matrix, int target){
        int r = 0;
        int c = matrix[0].length-1;
        while(r<matrix.length && c>=0){
            if(matrix[r][c]==target) return new int[] {r,c};
            if(matrix[r][c]<target) r++;
            else c--;

        }
        return new int[] {-1,-1};
    }
    public static void main(String[] args) {
        int[][] matrix = {
            {10,20,30,40,41},
            {15,25,35,45,46},
            {28,29,37,48,49},
            {33,34,38,50,51}
        };

        int target = 37;
        System.out.println(Arrays.toString(search2D(matrix, target)));
    }
}






