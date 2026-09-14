import java.util.*;
public class Even {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int num=sc.nextInt();
        System.out.println(isEven(num));
    }
    public static Boolean isEven(int num)
{
    if(num%2==0){
        return true;
    }
    else{
        return false;
    }
}}
