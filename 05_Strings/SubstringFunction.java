import java.util.*;
public class SubstringFunction{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the sentence :");
        String sentence = sc.nextLine();
        System.out.print("Enter the start index of name :");
        int n = sc.nextInt();
        System.out.print("Enter the end index of name :");
        int m = sc.nextInt();
        String name = sentence.substring(n,m);
        System.out.println("The name is : " + name + ".");
        sc.close();
    }
}