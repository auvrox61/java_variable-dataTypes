public class multiDimensional_array {
    public static void main(String args[]){
        int[][] matrix={
            {1,2,3,4},
            {5,6,7,8},
            {9,10,11,12}
        };
        System.out.println("Entry at position (2,3) : "+matrix[2][3]);
        for(int row=0;row<matrix.length;row++){
            for(int col=0;col<matrix[row].length;col++){
                System.out.print(matrix[row][col]+" ");
            }
            System.out.println();
        }
    }
}