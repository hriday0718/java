import java.util.*;
public class StringsBasics {
    public static void main(String args []){
        Scanner sc = new Scanner(System.in);
        String full_name1 = "Tony Stark";
        System.out.println(full_name1 + " add two lines to understand next and nextLine input difference :");
        String n1 = sc.next();
        sc.nextLine();//consuming the remaining first line.
        String n2 = sc.nextLine();
        System.out.println("next gives " + n1 + " whereas nextLine gives " + n2 + " as output.");
        sc.close();
    }
}
