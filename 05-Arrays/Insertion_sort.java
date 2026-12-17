public class Insertion_sort {
    public static void main(String[] args) {
        int a[]={1,4,6,2,8,1,7,4,5};
        sort(a);
        display(a);
        desc_sort(a);
        display(a);
    }
    public static void sort(int a[]){
        for(int i=1;i<a.length;i++){
            int value=a[i];
            int j=i-1;
            while(j>=0 && value<a[j]){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=value;
        }
    }
    public static void desc_sort(int a[]){
        for(int i=1;i<a.length;i++){
            int value=a[i];
            int j=i-1;
            while(j>=0 && value>a[j]){
                a[j+1]=a[j];
                j--;
            }
            a[j+1]=value;
        }
    }
    public  static void display(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
}}
