public class Kadane_algorithm{
    public static void main(String[] args){
        int a[]={-2};
        int max_sum=a[0];
        int cur_sum=0;
        for(int i=0;i<a.length;i++){
            cur_sum+=a[i];
            if(cur_sum>max_sum){
                max_sum=cur_sum;
            }
            if(cur_sum<0){
                cur_sum=0;
            }
        }
        System.out.print(max_sum);
    }
}