import java.util.*;
public class CountSetBits{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        int count = 0;
        while (n > 0){
            n = (n & n-1);
            count++;
        }System.out.println("Total number of set bits i.e. 1's is/are : " + count);
        sc.close();
    }
}