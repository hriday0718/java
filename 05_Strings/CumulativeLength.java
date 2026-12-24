import java.util.*;
public class CumulativeLength{
    public static void main(String args []){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number of strings : ");
        int n = sc.nextInt();
        sc.nextLine();   
        String arr[] = new String[n];
        int totLength = 0;
        System.out.println("Enter the strings : ");
        for (int i = 0 ; i < n ; i++){
            arr[i] = sc.nextLine();
            totLength += arr[i].length();
        }System.out.println("Total cumulative length is : " + totLength);
        sc.close();
    }
}