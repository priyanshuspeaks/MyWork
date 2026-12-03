package Pattern_BubbleAndSelection;

public class P1_Triangle {
    
    // For ulta triangle
    static void triOpp(int r, int c){
        if(r==0) return;

        if(c<r){
            System.out.print("*");
            triOpp(r,c+1);
        }
        else{
            System.out.println();
            triOpp(r-1,0);
        }
    }

    // For sidha triangle
     static void tri(int r, int c){
        if(r==0) return;

        if(c<r){
            tri(r,c+1);
            System.out.print("*");
        }
        else{
            tri(r-1,0);
            System.out.println();
        }
    }

    public static void main(String[] args) {
        int n = 5;
        triOpp(5,0);
        tri(5,0);

    }
}
