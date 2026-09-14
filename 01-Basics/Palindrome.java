import java.util.Scanner;

public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        System.out.println(IsPalindrome(num));
    }
    public static boolean IsPalindrome(int n){
        int temp=n,rev=0;
        for(int i=0;n!=0;i++){
            int rem=n%10;
            rev=(rev*10)+rem;
            n=n/10;
        }
        if(temp==rev){
            return true;
        }
        else{
            return false;
        }
    }
}
