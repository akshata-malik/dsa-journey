import java.util.Scanner;

public class Range_Prime {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the range");
        int r=sc.nextInt();
        prime(r);   
    }
    public static void prime(int r){
        int count=0;
        for (int i=1;i<=r;i++){
            for(int j=1;j<=i;j++){
                if(i%j==0){
                    count++;
                }
            }
            if(count==2){
                System.out.print(i+" ");
            }
            count=0;
        }
    }
}
