import java.util.*;
public class IntegerClass{
    public static void main (String args []){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a numeric string  : ");
        String str1 = sc.nextLine();
        System.out.print("Enter a integer number : ");
        int x1 = sc.nextInt();
        System.out.print("Enter another integer number : ");
        int x2 = sc.nextInt();
        //parseInt
        int num = Integer.parseInt(str1);
        System.out.println("parseInt of the given string is : " + num);
        //value of
        Integer number = Integer.valueOf(str1);
        System.out.println("Integer value of the given string is : " + number);
        //toString
        String str = Integer.toString(x1);
        System.out.println("String of the given Integer is : " + str);
        //compare
        int y = Integer.compare(x1,x2);
        if (y == 0){
            System.out.println(x1 + " is equal to " + x2);
        }else if(y < 0){
            System.out.println(x1 + " is smaller than " + x2);
        }else{
            System.out.println(x1 + " is greater than " + x2);
        }//max
        int y1 = Integer.max(x1,x2);
        System.out.println("Max value is : " + y1);
        //min
        int y2 = Integer.min(x1,x2);
        System.out.println("Min value is : " + y2);
        //Integer max value
        int m1 = Integer.MAX_VALUE;
        System.out.println("Max Integer value is : " + m1);
        //Integer min value
        int m2 = Integer.MIN_VALUE;
        System.out.println("Min Integer value is : " + m2);
        sc.close();
    }
}