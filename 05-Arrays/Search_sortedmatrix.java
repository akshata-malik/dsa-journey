public class Search_sortedmatrix{
    public static void main(String[] args) {
        int mat[][]={{10,20,30,40},{15,25,35,45},{27,29,37,48},{32,33,34,38}};
        int key=24;
        search(mat,key);
    }
    public static boolean search(int mat[][],int key) {
        int row=0;
        int col=mat.length-1;
        while (row<mat.length &&col>=0) {
            if(mat[row][col]==key){
                System.out.print("found at "+ row+","+col);
                return true;
            }
            else if(mat[row][col]>key){
                col--;
            }
            else{
                row++;
            }
        }
        System.out.print("Not Found");
            return false;
    }
}