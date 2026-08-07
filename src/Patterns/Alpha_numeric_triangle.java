package Patterns;

import java.util.Scanner;

public class Alpha_numeric_triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the row number:");
        int m = sc.nextInt();

        for (int i = 1; i <=m ; i++) {
            for (int j = 1; j <=i; j++) {
                if (i%2==0){
                    System.out.print((char)(j+64)+" ");
                }else {
                    System.out.print(j+" ");
                }
            }
            System.out.println();
        }

    }
}
