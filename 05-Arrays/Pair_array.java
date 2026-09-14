import java.util.Scanner;

public class Pair_array {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the size of an array:");
        int s=sc.nextInt();
        int arr[]=new int[s];
        createarr(arr,s);
        System.out.println("Elements present in an array:");
        printarr(arr, s);
        System.out.println("Pairs in an array are:");
        pairarr(arr);
    }
    public static void createarr(int arr[],int s) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the elements in the array:");
        for(int i=0;i<s;i++){
            arr[i]=sc.nextInt();
        }
    }
    public static void pairarr(int arr[]){
        for(int i=0;i<arr.length;i++){
            int k=1;k+=i;
            while(k<arr.length){
                System.out.print("("+arr[i]+","+arr[k]+")");
                k++;
            }
            System.out.println();
        }
    }
    public static void printarr(int arr[],int s) {
        for(int i=0;i<s;i++){
            System.out.println(arr[i]);
        }
    }
    }

