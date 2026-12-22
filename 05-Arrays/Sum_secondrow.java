public class Sum_secondrow {
    public static void main(String[] args) {
        int[][] nums = { {1,4,9},{11,4,3},{2,2,3} };
        System.out.print(sum(nums));
    }
    public static int sum(int nums[][]){
        int i=1;
        int add=0;
        for(int j=0;j<nums[0].length;j++){
            add+=nums[i][j];
        }
        return add;
    }
}
