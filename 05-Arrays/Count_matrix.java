public class Count_matrix {
    public static void main(String[] args) {
        int matrix[][]={{4,7,8},{8,8,7}};
        int num=7;
        System.out.print(count_num(matrix,num));
    }
    public static int count_num(int matrix[][],int num){
        int count=0;
        for(int row=0;row<matrix.length;row++){
            for(int col=0;col<matrix[0].length;col++){
                if(matrix[row][col]==num){
                    count++;
                }
            }
        }
        return count;
    }
}
