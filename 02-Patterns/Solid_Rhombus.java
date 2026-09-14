import java.util.Scanner;

public class Solid_Rhombus {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=1;j<=(n*2);j++){
                if(j>n-i && j<=(n*2)-i){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
