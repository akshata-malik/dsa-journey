import java.util.*;
public class Product_Func {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
        System.out.print("Product with paramters and return is"+ multiply(a, b));
        multiply_1();
        multiply_2(a, b);
        System.out.print("Product with no paramters and return is"+ multiply_3());
    }

public static int multiply(int a,int b){ //Parameters and return
    int product = a*b;
    return product;
}
public static void multiply_1(){ // No paramaters and no return
    Scanner sc= new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    int product=a*b;
    System.out.print("Product with no paramters and no return is"+ product);
}
public static void multiply_2(int a ,int b){ // no return and with parameters
    int product=a*b;
    System.out.print("Product with  paramters and no return is"+ product);
}
public static int multiply_3(){
    Scanner sc= new Scanner(System.in);
    int a=sc.nextInt();
    int b=sc.nextInt();
    int product=a*b;
    return product;
}
}