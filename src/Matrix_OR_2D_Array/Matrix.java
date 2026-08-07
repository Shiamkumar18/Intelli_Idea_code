package Matrix_OR_2D_Array;

import java.util.Scanner;

public class Matrix {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of row :");
        int row = sc.nextInt();
        System.out.println("Enter the size of column :");
        int column = sc.nextInt();
        int [][] arr = new int[row][column];
        for (int i = 0; i <arr.length ; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j]= sc.nextInt();
            }
        }
        Display_2D_Array(arr);


    }

    public static void Display_2D_Array (int[][] arr){
        for(int[] row: arr){
            for(int num:row){
                System.out.print(num+" ");
            }
            System.out.println();
        }
    }
}
