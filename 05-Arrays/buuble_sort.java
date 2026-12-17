public class buuble_sort {
    public static void main(String[] args) {
        int a[]={1,4,6,2,8,1,7,4,5};
        buuble_sort obj=new buuble_sort();
        obj.sort(a);
        display(a);
        obj.desc_sort(a);
        display(a);
    }
    public void sort(int a[]){
        for(int i=0;i<a.length-1;i++){
            boolean swap=false;
            for(int j=0;j<a.length-1-i;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                    swap=true;
                }
            }
            if(swap==false){
                break;
            }
        }
        
    }
    public void desc_sort(int a[]){
        for(int i=0;i<a.length-1;i++){
            boolean swap=false;
            for(int j=0;j<a.length-1-i;j++){
                if(a[j]<a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                    swap=true;
                }
            }
            if(swap==false){
                break;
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
