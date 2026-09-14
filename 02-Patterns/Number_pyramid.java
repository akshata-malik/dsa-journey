import java.util.Scanner;

public class Number_pyramid {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        System.out.print("Enter n values:");
        int n=sc.nextInt();
        int k=1;
        for(int i=0;i<n;i++){
            for(int j=1;j<=n*2-1;j++){
                if(j<n-i || j>n+i){
                    System.out.print(" ");
                }
                else if (i%2==0 && j%2==0){   
                    System.out.print(k);
                }
               else if(i%2!=0 && j%2!=0){
                System.out.print(k);
            }
            else{
                System.out.print(" ");
            }
        }
         k++;
            System.out.println();
    }
            }
        }
    

