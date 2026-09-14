import java.util.Scanner;

public class Average {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the numbers a,b,c:");
        int a=sc.nextInt();
        int b=sc.nextInt();
        int c=sc.nextInt();
        System.out.print("Average "+"is "+CheckAverage(a, b, c));
    }
    public static int CheckAverage(int x,int y,int z){
        return (x+y+z)/2;
    }
}
