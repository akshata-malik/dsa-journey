import java.util.*;
public class Reverse_array1 {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int s=sc.nextInt();
        int arr[]=new int[s];
        createarr(arr,s);
        System.out.println("Reverse of an array:");
        reversearr(arr);
        printarr(arr, s);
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
    public static void reversearr(int arr[]){
        int temp=0,start=0,end=arr.length-1;
        while(start<end){
            temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            start++;
            end--;
        }
    }
}
