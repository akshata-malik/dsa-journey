import java.util.*;
public class Triplet_array {
    public static void main(String[] args) {
        int a[]={-1, 0, 1, 2, -1, -4};
        check(a);
    }
    public static void check(int a[]){
        Arrays.sort(a);
        for(int i=0;i<a.length-2;i++){
            if(i>0 && a[i]==a[i-1]){
    continue;
}
            int left=i+1;
            int right=a.length-1;
            while(left<right){
                int ans=a[i]+a[left]+a[right];
                if(ans>0){
                    right--;
                }
                else if(ans<0){
                    left++;
                }
                else{
                    System.out.print("["+a[i]+","+a[left]+","+a[right]+"]");
                    System.out.println();
                    left++;
                    right--;
                 while(left<right && a[left]==a[left-1]){
                        left++;
                    }

                    while(left<right && a[right]==a[right+1]){
                        right--;
                    }}
        }

            }
        }
}

