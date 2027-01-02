import java.util.*;
public class SelectionSort{
    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of elements : ");
        int n = sc.nextInt();
        int a[] = new int[n];
        System.out.println("Enter the elements : ");
        for(int i = 0;i < a.length;i++){
            a[i] = sc.nextInt();
        }//selection sort
        for(int i = 0;i < a.length;i++){
            int smallest = i;
            for (int j = i+1;j < a.length;j++){
                if(a[smallest] > a[j]){
                    smallest = j;
                }
            }int temp = a[smallest];
            a[smallest] = a[i];
            a[i] = temp;
        }System.out.println("The sorted elements are : " + Arrays.toString(a));
        sc.close();
    }
}