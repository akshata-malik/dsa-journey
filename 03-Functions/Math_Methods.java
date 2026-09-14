import java.util.Scanner;

public class Math_Methods {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the number:");
        int n1=sc.nextInt();
        int n2=sc.nextInt();
        System.out.println("Minimum number is "+minimum(n1, n2));
        System.out.println("Maximum number is "+maximum(n1, n2));
        System.out.println("Power of "+n1+" to "+n2+" is "+power(n1, n2));
        System.out.println("Absolute values of "+n1+" is "+absolute(n1));
        System.out.println("Square of "+n1+" is "+square(n1));
    }
    public static int minimum(int n1,int n2){
        int res=Math.min(n1,n2);
        return res;
    }
    public static int maximum(int n1,int n2){
        int res=Math.max(n1,n2);
        return res;
    }
    public static int power(int n1,int n2){
        int res=(int) Math.pow(n1,n2);
        return res;
    }
    public static int absolute(int n1){
        int res=Math.abs(n1);
        return res;
    }
    public static int square(int n1){
        int res=(int) Math.sqrt(n1);
        return res;
    }

}
