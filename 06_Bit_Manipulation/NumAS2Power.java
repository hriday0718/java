import java.util.*;
public class NumAS2Power{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        if(n > 0 && (n & (n-1))== 0){
            System.out.println("The number is a power of 2.");
        }else{
            System.out.println("The number isn't a power of 2.");
        }sc.close();
    }
}