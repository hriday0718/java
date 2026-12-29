import java.util.*;
public class ReverseString {
    public static void main(String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter a string : ");
        String input = sc.nextLine();
        StringBuilder sb = new StringBuilder(input);
        int front = 0;
        int back = sb.length()-1;
        while(front < back){
            char frontChar = sb.charAt(front);
            char backChar = sb.charAt(back);
            sb.setCharAt(front, backChar);
            sb.setCharAt(back,frontChar);
            front++;
            back--;
        }System.out.println("The reversed string is : " + sb);
        sc.close();
    }
}
