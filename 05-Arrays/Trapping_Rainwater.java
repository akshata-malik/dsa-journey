public class Trapping_Rainwater {
    public static void main(String[] args) {
        int a[]={4,2,3};
        int max_left[]=new int[a.length];
        int min_left[]=new int[a.length];
        Trapping_Rainwater  obj=new Trapping_Rainwater();
        System.out.print(obj.rainwater(a));
    }
    public int rainwater(int a[]){
        int max_left[]=new int[a.length];
        int min_left[]=new int[a.length];
        max_left[0]=a[0];
        for(int i=1;i<a.length;i++){
            max_left[i]=Math.max(a[i],max_left[i-1]);
        }
        min_left[a.length-1]=a[a.length-1];
        for(int i=a.length-2;i>=0;i--){
            min_left[i]=Math.max(a[i],min_left[i+1]);
        }
        int trapped_water=0;
        int wt;
        for(int i=0;i<a.length;i++){
            wt=Math.min(max_left[i],min_left[i]);
            trapped_water+=wt-a[i];
        }
        return trapped_water;
    }
}
