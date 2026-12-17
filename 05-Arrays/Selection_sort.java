public class Selection_sort {

    public static void main(String[] args) {
        int a[]={1,4,6,2,8,1,7,4,5};
        sort(a);
        display(a);
        desc_sort(a);
        display(a);
    }
    public static void sort(int a[]){
        for(int i=0;i<a.length-1;i++){
            int min_value=i;
            for(int j=i+1;j<a.length;j++){
                if(a[j]<a[min_value]){
                    min_value=j;
                }
            }
            int temp=a[i];
                a[i]=a[min_value];
                a[min_value]=temp;
        }
    }
    public static void desc_sort(int a[]){
        for(int i=0;i<a.length-1;i++){
            int max_value=i;
            for(int j=i+1;j<a.length;j++){
                if(a[j]>a[max_value]){
                    max_value=j;
                }
            }
            int temp=a[i];
                a[i]=a[max_value];
                a[max_value]=temp;
        }
    }
    public  static void display(int a[]){
        for(int i=0;i<a.length;i++){
            System.out.print(a[i]+" ");
        }
        System.out.println();
    }
}