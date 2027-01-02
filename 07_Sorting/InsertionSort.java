import java.util.*;
public class InsertionSort{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements : ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elements : ");
        for(int i = 0;i < a.length;i++){
            a[i] = sc.nextInt();
        }//insertion sort
        for (int i = 1;i < a.length;i++){
            int current = a[i];
            int j = i-1;
            while(j >= 0 && current < a[j]){
                a[j+1] = a[j];
                j--;
            }//placement
            a[j+1] = current;
        }
        System.out.println("The sorted elements are : " + Arrays.toString(a));
        sc.close();
    }
}