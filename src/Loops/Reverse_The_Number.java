package Loops;

import java.util.Scanner;

public class Reverse_The_Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the number:");
        int num = sc.nextInt();

        int rev=0;
        while (num!=0){
            int LastDigit = num%10;
            rev*=10;
            rev+=LastDigit;
            num/=10;
        }
        System.out.println("your Reverse Number is : " + rev);
    }
}
