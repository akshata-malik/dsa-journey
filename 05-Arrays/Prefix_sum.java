import java.util.Scanner;

public class Prefix_sum {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        int prefix[]=new int[n];
        createarr(arr, n);
        sum_subarrays(prefix, arr);

    }
     public static void createarr(int arr[],int s) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements in the array:");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static void prefixarr(int arr[],int prefix[]){
        int sum=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            prefix[i]=sum;
        }
    }
    public static void sum_subarrays(int prefix[],int arr[]){
        prefixarr(arr, prefix);
        int res=0;
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                res=i==0?prefix[j]:prefix[j]-prefix[i-1];
                System.out.print(res+" ");
            }
        }

    }
}
