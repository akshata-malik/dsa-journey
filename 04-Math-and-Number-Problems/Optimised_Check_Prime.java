import java.util.Scanner;
public class Optimised_Check_Prime {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        System.out.println(prime(n));
    }
    public static Boolean prime(int n){
         if(n<=1){
            return false;
         }
        for(int i=2;i<=Math.sqrt(n);i++){
            if (n%i==0){
                return false;
            }
        }
        return true;
    }
}
