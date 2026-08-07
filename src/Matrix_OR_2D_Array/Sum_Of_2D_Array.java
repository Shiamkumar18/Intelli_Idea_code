package Matrix_OR_2D_Array;

import java.util.Scanner;

public class Sum_Of_2D_Array {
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

        int index = -1;
        int MaxSum= Integer.MIN_VALUE;
        for (int i = 0; i <arr.length ; i++) {
            int sum =0;
            for (int j = 0; j <arr[i].length ; j++) {
                sum+=arr[i][j];
                if (sum>MaxSum){
                    MaxSum=sum;
                    index=i;
                }
            }
        }
        System.out.println("row of the array with Maximum Sum is :" + index + " And the Sum of this row " + MaxSum);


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
