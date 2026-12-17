import java.util.Scanner;

public class Twice_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int a[]=new int[n];
        for(int i=0;i<n;i++){
            a[i]=sc.nextInt();
        }
        System.out.print(check_twice(a));
    }
    public static boolean check_twice(int a[]){
        boolean value=false;
        for(int i=0;i<a.length;i++){
            int count=0;
            for(int j=i+1;j<a.length;j++){
                if(a[i]==a[j]){
                    return true;
                }
            }
        }
        return false;
    }
}
