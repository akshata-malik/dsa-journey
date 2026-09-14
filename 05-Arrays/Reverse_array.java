import java.util.Scanner;
//Using Another array to reverse the elements
public class Reverse_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int s=sc.nextInt();
        int arr[]=new int[s];
        int rev_arr[]=new int[arr.length];
        createarr(arr,s);
        System.out.println("Reverse of an array:");
        reversearr(arr,rev_arr);
        printarr(rev_arr, s);
    }
    public static void createarr(int arr[],int s) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements in the array:");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static void reversearr(int arr[],int rev_arr[]){
        int k=0;
        for(int i=arr.length-1;i>=0;i--){
            rev_arr[k]=arr[i];
            k++;
        }
    }
    public static void printarr(int rev_arr[],int s) {
        for(int i=0;i<s;i++){
            System.out.print(rev_arr[i]+" ");
        }
    }
}
