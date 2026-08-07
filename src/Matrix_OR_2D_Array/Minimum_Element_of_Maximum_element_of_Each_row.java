package Matrix_OR_2D_Array;

import java.util.Scanner;

public class Minimum_Element_of_Maximum_element_of_Each_row {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of row :");
        int m = sc.nextInt();
        System.out.println("Enter the size of column:");
        int n = sc.nextInt();

        int [][] arr = new int[m][n];
        for (int i = 0; i <m ; i++) {
            for (int j = 0; j <n ; j++) {
                System.out.println("Enter the element of row " + (i) +" column "+(j));
                arr[i][j]=sc.nextInt();
            }
        }
        Display_2D_Array(arr);


        int minimum = Integer.MAX_VALUE;
        for (int i = 0; i <arr.length ; i++) {
            int maximum=Integer.MIN_VALUE;
            for (int j = 0; j <arr[i].length ; j++) {
                if (maximum<arr[i][j]){
                    maximum=arr[i][j];
                }
            }
            if (maximum<minimum){
                minimum=maximum;
            }
        }
        System.out.println(minimum);
    }

    public static  void Display_2D_Array (int [][] arr){
        for (int i = 0; i <arr.length ; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
    }
}
