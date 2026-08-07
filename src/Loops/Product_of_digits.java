package Loops;

import java.util.Scanner;

public class Product_of_digits {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number :");
        int num = sc.nextInt();

        int product=1;

        while (num!=0){
            int ld = num%10; // ld= LastDigit
            if (ld!=0){ // for skip 0
                product=product*ld;
            }
            num=num/10;
        }
        System.out.println("product of digits: " + product);
    }
}
