import java.util.Scanner;

public class Linear_Search{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int s=sc.nextInt();
        int arr[]=new int[s];
        createarr(arr,s);
        printarr(arr,s);
        System.out.print("Enter the element to be searched:");
        int key=sc.nextInt();
        System.out.println(searcharr(arr,s,key));
    }
    public static void createarr(int arr[],int s) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements in the array:");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static void printarr(int arr[],int s) {
        System.out.println("The elements in the array:");
        for(int i=0;i<s;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }
    public static int searcharr(int arr[],int s,int key){
        for(int i=0;i<s;i++){
                if(arr[i]==key){
                    return i;
                }            
        }
        return -1;
    }
}