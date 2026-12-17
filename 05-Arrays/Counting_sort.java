import java.util.*;
public class Counting_sort {
    public static void main(String[] args) {
        int a[]={1,4,1,3,2,4,3,7};
        sort(a);
        display(a);
        desc_sort(a);
        display(a);
    }
    public  static void sort(int a[]){
        int range=a[0];
        for(int i=0;i<a.length;i++){
            range=Math.max(a[i],range);
        }
        int count_arr[]=new int[range+1];
        for(int i=0;i<a.length;i++){
            count_arr[a[i]]++;
        }
        int j=0;
        for(int i=0;i<count_arr.length;i++){
            while(count_arr[i]>0){
                a[j]=i;
                j++;
                count_arr[i]--;
            }
        }
    }
    public  static void desc_sort(int a[]){
        int range=a[0];
        for(int i=0;i<a.length;i++){
            range=Math.max(a[i],range);
        }
        int count_arr[]=new int[range+1];
        for(int i=0;i<a.length;i++){
            count_arr[a[i]]++;
        }
        int j=0;
        for(int i=count_arr.length-1;i>=0;i--){
            while(count_arr[i]>0){
                a[j]=i;
                j++;
                count_arr[i]--;
            }
        }
    }
    public static void display(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
}
