import java.util.Scanner;

public class Sub_Arrays {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int s=sc.nextInt();
        int arr[]=new int[s];
        createarr(arr,s);
        printarr(arr, s);  
        System.out.println("The sub arrays are:");
        subarr(arr);
    }
    public static void createarr(int arr[],int s) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements in the array:");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static void printarr(int arr[],int s) {
        for(int i=0;i<s;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static void subarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            for(int j=i;j<arr.length;j++){
                int sum=0;
                for(int k=i;k<=j;k++){
                    System.out.print(arr[k]+" ");
                    sum+=arr[k];
                }
                System.out.print("sum="+sum);
                System.out.println();
            }
            System.out.println();
        }
    }
}
