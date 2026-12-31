import java.util.*;
public class ToggleBit{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number : ");
        int n = sc.nextInt();
        System.out.print("Enter the position : ");
        int pos = sc.nextInt();
        int bM = 1 << pos;
        //using XOR
        int newNum = n ^ bM;
        System.out.println("Updated number is : " + newNum);
        sc.close();
    }
}