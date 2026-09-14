import java.util.Scanner;
public class Optimized_Range_Prime {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter the range");
        int r=sc.nextInt();
        prime(r);
    }
    public static void prime(int r){
        for (int i=2;i<=r;i++){ //n times
            boolean value=true;
            for(int j=2;j<=Math.sqrt(i);j++){  //root n ti
                if(i%j==0){
                    value=false;
                    break;
                }
            }
            if(value){
                System.out.println(i+" ");
            }
            }
        }
    }

