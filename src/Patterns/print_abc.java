package Patterns;

import java.util.Scanner;

public class print_abc {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the row number:");
        int m = sc.nextInt();
        System.out.println("enter the colum number");
        int n = sc.nextInt();

        for (int i = 1; i <=m ; i++) {
            for (int j = 1; j <=n ; j++) {
                System.out.print((char)(j+64) +" ");
            }
            System.out.println();
        }
    }
}
