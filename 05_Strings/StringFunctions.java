import java.util.*;
public class StringFunctions{
    public static void main (String args[]){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter String one :");
        String name1 = sc.nextLine();
        System.out.print("Enter String two :");
        String name2 = sc.nextLine();

        //concatenation
        String fullName = name1 + " " + name2;
        System.out.println("Concatenated Strings is : " + fullName);
        //length 
        System.out.println("Length of full string is : " + fullName.length());
        //charAt
        for (int i = 0;i < fullName.length();i++){
            System.out.println(fullName.charAt(i));
        }
        //comparison
        if (name1.compareTo(name2) == 0){
            System.out.println("Strings are equal.");
        }else{
            System.out.println("Strings aren't equal.");
        }sc.close();
    }
}