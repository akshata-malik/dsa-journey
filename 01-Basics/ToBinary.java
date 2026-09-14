import java.util.Scanner;

public class ToBinary {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a decimal number:");
        int n=sc.nextInt();
        System.out.print("Binary form of "+n+" is "+Convert(n));
    }
    public static int Convert(int n){
        int bin=0;
        for(int i=0;n>0;i++){
            int r=n%2;
            bin+=(r*(int)Math.pow(10, i));
            n/=2;
        }
        return bin;
    }
}
