import java.util.*;
public class BinaryDecimalConversion{
    public static void binaryConversion(int n){
        if(n == 0){
            System.out.println("0");
            return;
        }else if(n < 0){
            System.out.println("Invalid input.");
            return;
        }else{
            int i = 0;
            int a[] = new int[32];
            while(n > 0){
                a[i] = n%2;
                n = n/2;
                i++;
            }for(int j = i-1;j >= 0;j--){
                System.out.print(a[j]);
            }System.out.println();
        }return;
    }public static void decimalConversion(int b){
        int c = 0;
        int num = 0;
        while(b > 0){
            int digit = b % 10;
            if(digit != 0 && digit != 1){
                System.out.println("Invalid binary number.");
                return;
            }
            if(digit == 1){
                num += (int) Math.pow(2,c);
            }b /= 10;
            c++;
        }System.out.println("The decimal conversion of the binary number is : " + num);
        return;
    }public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter 1 for decimal to binary conversion.");
        System.out.println("Enter 2 for binary to decimal conversion.");
        System.out.print("Enter your choice : ");
        int ch = sc.nextInt();
        switch(ch){
            case 1 : System.out.print("Enter the decimal number : ");
            int n = sc.nextInt();
            binaryConversion(n);
            break;

            case 2 : System.out.print("Enter the binary number : ");
            int x = sc.nextInt();
            decimalConversion(x);
            break;

            default : System.out.println("Invalid choice!!");
        }sc.close();
    }
}