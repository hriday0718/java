import java.util.*;
public class SpiralMatrix{
    public static void main(String [] args){
        Scanner sc = new Scanner (System.in);
        System.out.print("Enter the number of rows of the matrix :");
        int row = sc.nextInt();
        System.out.print("Enter the number of columns of the matrix :");
        int col = sc.nextInt();
        int matrix[][] = new int [row][col];
        for (int i = 0 ; i < row ; i++){
            for (int j = 0 ; j < col ; j++){
                matrix[i][j] = sc.nextInt();
            }
        }int rowStart = 0;
        int rowEnd = row - 1;
        int colStart = 0;
        int colEnd = col - 1;
        while (rowStart <= rowEnd && colStart <= colEnd){
            for (col = colStart ; col <= colEnd ; col++){
                System.out.print(matrix[rowStart][col] + " ");
            }rowStart++;
            for (row = rowStart ; row <= rowEnd ; row++){
                System.out.print(matrix[row][colEnd] + " ");
            }colEnd--;
            for (col = colEnd ; col >= colStart ; col--){
                System.out.print(matrix[rowEnd][col] + " ");
            }rowEnd--;
            for (row = rowEnd ; row >= rowStart ; row--){
                System.out.print(matrix[row][colStart] + " ");
            }colStart++;
        }
    }
}