import java.util.Scanner;

public class Binary_Search {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int s=sc.nextInt();
        int arr[]=new int[s];
        createarr(arr,s);
        System.out.print("Enter the key to be searched:");
        int k=sc.nextInt();
        int index=searcharr(arr,k);
        if(index==-1){
            System.out.print("Not present in the array");
        }
        else{
            System.out.print("Present in array at "+index);
        }
    }
    public static void createarr(int arr[],int s) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements in the array:");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static int searcharr(int arr[],int key){
        int start=0,end=arr.length-1,mid=0;
        while(start<=end){
            mid=(start+end)/2;
            if(arr[mid]==key){
                return mid;
            }
            else if(arr[mid]<key){
                start=mid+1;
            }
            else{
                end=mid-1;
            }

        }
        return -1;
    }
}
