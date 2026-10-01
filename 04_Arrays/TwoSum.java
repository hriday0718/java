import java.util.*;
class TwoSum{
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the size of the array :");
        int size = sc.nextInt();
        int arr [] = new int [size];
        System.out.print("Enter the elements of the array :");
        for (int i = 0 ; i < size ; i++){
            arr[i] = sc.nextInt();
        }int isPresent = 0;
        System.out.print("Enter the target :");
        int target = sc.nextInt();
        for (int i = 0 ; i < size ; i++){
            for (int j = i + 1 ; j < size ; j++){
                if (arr[j] == target - arr[i]){
                    System.out.println("The indices of the elements are [" +  i + "," + j + "] that sum up to the target " + target);
                    isPresent = 1;
                }
            }
        }if (isPresent == 0){
            System.out.println("No element Found that sum up to the target value.");
        }
    }
}