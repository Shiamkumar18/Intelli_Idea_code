package Patterns;

import java.util.Scanner;

// this only valid for odd number // like n=odd

public class star_plus {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int n = sc.nextInt();
        int temp = (n/2+1); // for finding the middle row and colum


        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n; j++) {
                if (i==temp || j==temp){
                    System.out.print("* ");
                }else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
