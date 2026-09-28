import java.util.*;
public class MatrixTranspose{
    public static void main(String [] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number of rows :");
        int row = sc.nextInt();
        System.out.print("Enter the number of columns :");
        int col = sc.nextInt();
        System.out.println("Enter the elements of the matrix :");
        int matrix[][] = new int [row][col];
        for (int i = 0 ; i < row ; i++){
            for (int j = 0 ; j < col ; j++){
                matrix[i][j] = sc.nextInt();
            }
        }//the matrix
        System.out.println("The matrix is :");
        for (int i = 0 ; i < row ; i++){
            for (int j = 0 ; j < col ; j++){
                System.out.print(matrix[i][j] + " ");
            }System.out.println();
        }//transpose
        System.out.println("The transpose of the matrix.");
        for (int j = 0 ; j < col ; j++){
            for (int i = 0 ; i < row ; i++){
                System.out.print(matrix[i][j] + " ");
            }System.out.println();
        }
    }
}