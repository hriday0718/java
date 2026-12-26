import java.util.*;
public class Username{
    public static void main(String args []){
        Scanner sc = new Scanner (System.in);
        System.out.print("enter your email in 'abc@gmail.com' format : ");
        String email = sc.nextLine();
        String username = " ";
        for (int i = 0 ; i < email.length() ; i++){
            if(email.charAt(i) == '@'){
                break;
            }else{
                username += email.charAt(i);
            }
        }System.out.println("The username for the given email is : " + username);
        sc.close();
    }
}