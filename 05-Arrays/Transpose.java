public class Transpose {
    public static void main(String[] args) {
        int[][] nums = { {1,4,9},{11,4,3},{2,2,3} };
        int row=nums.length;
        int col=nums[0].length;
        int[][] result = new_matrix(nums, row, col);
for(int i = 0; i < result.length; i++) {
    for(int j = 0; j < result[i].length; j++) {
        System.out.print(result[i][j] + " ");
    }
    System.out.println();
}
    }
    public static  int[][] new_matrix(int nums[][],int row,int col){
        int new_row=col;
        int new_col=row;   
        int[][] transpose = new int[col][row];
        for(int i=0;i<new_row;i++){
            for(int j=0;j<new_col;j++){
                transpose[j][i] = nums[i][j];
            }
            System.out.println();
        }
        return transpose;
    }
}
