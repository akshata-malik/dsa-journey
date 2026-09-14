import java.util.Scanner;

public class Hollow_Rhombus {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        int s=(n*2)-1;
        for(int i=0;i<n;i++){
            for(int j=1;j<=(n*2)-1;j++){
                if(i==0||i==n-1){
                    if(j>=n-i && j<=s-i){
                        System.out.print("*");
                    }
                    else{
                        System.out.print(" ");
                    }
                }
                else if((j==(n-i))||(j==s-i)){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }}
            System.out.println();
        }
    }
}
