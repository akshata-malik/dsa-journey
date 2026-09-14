import java.util.Scanner;

public class Sum_Of_Digits {
    public static void main(String[] args){
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        System.out.print("Sum of digits of "+n+" is "+sum(n));
    }
    public static int sum(int n){
        int res=0;
        for(int i=0;n!=0;i++){
            int rem=n%10;
            res=rem+res;
            n=n/10;
        }
        return res;
    }
}
