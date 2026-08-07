package Loops;

import java.util.Scanner;

public class highest_factor_apart_itself {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int n = sc.nextInt();
        int hf = 1;


        for (int i = 1; i<n; i++) {
            if (n%i==0){
                hf=i;
            }
        }
        System.out.println("highest factor of the number is (apart itself ) = " + hf);
    }
}
