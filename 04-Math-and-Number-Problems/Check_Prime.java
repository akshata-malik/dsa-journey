import java.util.*;
public class Check_Prime{
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n=sc.nextInt();
        if(n>-1){
        prime(n);}
        else{
            System.out.println("Its not a prime number");
        }
    }
    public static void prime(int n){
        int count=0;
        for(int i=1;i<=n;i++){
            if (n%i==0){
                count++;
            }
        }
        if(count==2){
            System.out.println("Its a prime number");
        }
        else{
            System.out.println("Its not a prime number");
        }
    }
}