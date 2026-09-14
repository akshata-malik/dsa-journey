import java.util.Scanner;

public class Largest_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int s=sc.nextInt();
        int arr[]=new int[s];
        createarr(arr,s);
        System.out.print("The largets element in the array is "+large_num_array(arr));
    }
    public static void createarr(int arr[],int s) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements in the array:");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static int large_num_array(int arr[]){
        int max=arr[0];
        for(int i=1;i<arr.length;i++){
                if(arr[i]>max){
                    max=arr[i];
                }
            }
            return max;
        }
    }

