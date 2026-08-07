package Patterns;

import java.util.Scanner;

public class star {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the row  number:");
        int m = sc.nextInt();
        System.out.println("enter the column number ");
        int n = sc.nextInt();

        for (int i = 0; i <m ; i++) {
            for (int j = 0; j <n ; j++) {
                System.out.print("*"+" ");
            }
            System.out.println();

        }
    }
}
