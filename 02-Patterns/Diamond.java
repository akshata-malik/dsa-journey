import java.util.Scanner;

public class Diamond {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            for(int j=1;j<=(n*2)-1;j++){
                if(j<n-i || j>n+i){
                    System.out.print(" ");
                }
                else{
                    System.out.print("*");
                }
            }
            System.out.println();
        }
       int k=n*2-1;
        for(int i=0;i<n;i++){
            {
                if(i==0){
                    continue;
                }
            }
            for(int j=1;j<=(n*2)-1;j++){
                if(j>=i+1 && j<=k-i){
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
