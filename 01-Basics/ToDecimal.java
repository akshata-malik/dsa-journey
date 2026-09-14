import java.util.Scanner;

public class ToDecimal {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the binary number:");
        int n=sc.nextInt();
        System.out.print("Binary to Decimal of "+n+" is "+Convert_2(n));
    }
    public static int Convert(int n){
        int dec=0,i=0;
        while(n!=0){
            int temp=n%10;
            int prod=(int) Math.pow(2,i);
            dec+=(temp*prod);
            n=n/10;i++;
        }
        return dec;
    }
    public static int Convert_2(int n){
        int dec=0;
        for(int i=0;n!=0;i++){
            int temp=n%10;
            int prod=(int) Math.pow(2,i);
            dec+=(temp*prod);
            n=n/10;
        }
        return dec;
    }
}
