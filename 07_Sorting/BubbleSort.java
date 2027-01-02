import java.util.*;
public class BubbleSort{
    public static void main(String args []){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number of elements : ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elements : ");
        for(int i = 0;i < a.length;i++){
            a[i] = sc.nextInt();
        }//bubble sort
        for(int i = 0;i < a.length-1;i++){
            for(int j = 0;j < a.length-i-1;j++){
                if(a[j] > a[j+1]){
                    int temp = a[j];
                    a[j] = a[j+1];
                    a[j+1] = temp;
                }
            }
        }System.out.println("The sorted elements are : " + Arrays.toString(a));
        sc.close();
    }
}